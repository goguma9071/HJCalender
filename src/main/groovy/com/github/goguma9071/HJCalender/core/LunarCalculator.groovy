package com.github.goguma9071.HJCalender.core

import io.github.kawamuray.wasmtime.*
import java.io.IOException
import java.nio.file.Files
import java.nio.file.Path
import java.nio.file.Paths
import java.util.Optional
import java.net.URISyntaxException

class LunarCalculator implements AutoCloseable {

    private Engine engine
    private Store<Void> store
    private Instance instance

    LunarCalculator() {
        this.engine = new Engine()
        this.store = new Store<>(engine, null) // host state는 일단 null
        
        try {
            // Wasm 모듈 로드
            // 리소스 경로를 사용하여 WASM 파일 로드
            def resource = getClass().getResource("/com/github/goguma9071/HJCalender/core/SexagenaryCycleYears.hs")
            if (resource == null) {
                throw new IOException("SexagenaryCycleYears.hs not found in resources")
            }
            def wasmPath = Paths.get(resource.toURI())
            def moduleBytes = Files.readAllBytes(wasmPath)

            def module = new Module(engine, moduleBytes)
            this.instance = new Instance(store, module, Optional.empty())
        } catch (IOException | WasmtimeException | URISyntaxException e) {
            // 예외 발생 시, 생성된 engine과 store를 닫고 다시 예외를 던집니다.
            closeResources()
            throw new RuntimeException("Failed to load or instantiate Wasm module: " + e.getMessage(), e)
        }
    }

    /**
     * 그레고리안 날짜를 입력받아 음력 날짜를 계산합니다.
     * Wasm 모듈에 정의된 'calculate_lunar_date' 함수를 호출한다고 가정합니다.
     * 실제 Wasm 함수의 시그니처에 따라 매개변수와 반환 타입을 조정해야 합니다.
     */
    String calculateLunarDate(int year, int month, int day) {
        Optional<Func> calculateFuncOpt = instance.getFunc(store, "calculate_lunar_date")

        if (calculateFuncOpt.isPresent()) {
            Func calculateFunc = calculateFuncOpt.get()
            // Wasm 함수 호출
            // TODO: 실제 Wasm 함수의 시그니처와 일치하도록 매개변수 및 반환 타입 조정 필요
            Val[] results = calculateFunc.call(store, [Val.i32(year), Val.i32(month), Val.i32(day)] as Val[])

            // TODO: Wasm 모듈의 반환 값 처리 방식에 따라 결과 파싱 필요
            if (results.length > 0 && results[0].type() == WasmValType.I32) { // 반환 타입이 i32라고 가정
                return String.valueOf(results[0].i32()) // 일단 i32를 문자열로 반환
            } else {
                throw new RuntimeException("Unexpected result type or no result from Wasm function.")
            }
        } else {
            throw new RuntimeException("Wasm function 'calculate_lunar_date' not found.")
        }
    }

    private void closeResources() {
        if (instance != null) {
            instance.close()
            instance = null
        }
        if (store != null) {
            store.close()
            store = null
        }
        if (engine != null) {
            engine.close()
            engine = null
        }
    }

    @Override
    void close() throws Exception {
        closeResources()
    }
}