zodiac :: Integer -> String

zodiac year = 
    let
        animals = ["monkey", "chicken", "dog", "pig", "rat", "cow", "tiger", "rabbit", "dragon", "snake", "horse", "ship"]
        index = fromIntegral (year `mod `12)

    in animals !! index


