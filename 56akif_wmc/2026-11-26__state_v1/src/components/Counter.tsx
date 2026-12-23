import { useState } from "react";



const Counter = () => {

    const [counter, setCounter] = useState<number>(0);

    const onCounterClicked = () => {
        setCounter(counter => counter + 1);
    }

    return (
        <>
            <button onClick={onCounterClicked}>Hochzählen</button>
            <p>Wert: {counter}</p>
        </>
    )
}

export default Counter