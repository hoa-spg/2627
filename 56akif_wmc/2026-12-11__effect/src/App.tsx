import { useEffect, useState } from "react";
import Clock from "./Clock";




function App() {

  const [count1, setCount1] = useState<number>(0);
  const [count2, setCount2] = useState<number>(1);
  const [showClock, setShowClock] = useState<boolean>(true);

  // wird nur einmal ausgeführt (initiale Rendering)
  useEffect(() => {
    console.log("Komponente App erzeugt");
  }, []);

  // bei Änderung von count1 (und initial)
  useEffect(() => {
    console.log("C1: ", count1);
  }, [count1]);

  // bei Änderung von count2 (und initial)
  useEffect(() => {
    console.log("C2: ", count2);
  }, [count2]);

  return (
    <>
      <button onClick={() => setCount1(c => c + 1)}>+1</button>
      <div>Count1: {count1}</div>
      <button onClick={() => setCount2(c => c + 3)}>+3</button>
      <div>Count2: {count2}</div> 
      <button onClick={() => setShowClock(!showClock)}>Show/hide Clock</button>
      {showClock && <Clock />} 
    </>
  )
}

export default App
