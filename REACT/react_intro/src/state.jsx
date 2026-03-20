import { useState } from "react";
function State(){
    const [fruit, setFruit] = useState("Mango");

    const setFruitHandler = () => {
       setFruit(fruit === "Mango" ? "Apple" : "Mango");

    };
    //counter
    const [counter, setCounter] = useState(0);
    const setCounterHandler = () => {
        setCounter(counter+1);
    };
    
    //toggle fruit and increment counter
    const toggleFruitAndIncrementCounter = () => {
        setFruit(fruit === "Mango" ? "Apple" : "Mango");
        setCounter(counter + 1);
    };

    

    return (<div>
        <h3 style={{ color: "blue", textAlign: "center" }}>Fruit is: {fruit}</h3>
        <h3 style={{ color: "green", textAlign: "center" }}>Counter is: {counter}</h3>
            <button style={{ backgroundColor: "black", color: "white", padding: "10px", borderRadius: "5px", border: "none", cursor: "pointer" }} onClick={setFruitHandler}>Set Fruit</button>
            <button style={{ backgroundColor: "black", color: "white", padding: "10px", borderRadius: "5px", border: "none", cursor: "pointer" }} onClick={setCounterHandler}>Increment Counter</button>
            <button style={{ backgroundColor: "black", color: "white", padding: "10px", borderRadius: "5px", border: "none", cursor: "pointer" }} onClick={toggleFruitAndIncrementCounter}>Toggle Fruit & Increment Counter</button>
        </div>
    );

}
export default State;