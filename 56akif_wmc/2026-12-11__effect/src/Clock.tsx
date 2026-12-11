import { useEffect, useState } from "react";

const Clock = () => {

    // eslint-disable-next-line @typescript-eslint/no-unused-vars
    const [time, setTime] = useState<Date>(new Date());

    useEffect( () => {
        const intervalId = setInterval(() => {
            setTime(new Date());
            console.log("Setting new time");
        }, 1000);

        // Aufräumen
        return () => {
            clearInterval(intervalId);
        }
        
    }, []);
    


    return (
        <>
            <h2>Time</h2>
            <div>{time.toLocaleTimeString('de-AT')}</div>
        </>
    )

}

export default Clock;