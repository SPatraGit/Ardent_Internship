function Component()
{
    let a = 10;
    let b = 26;
  return(
    <>
        <div>
            <h3>Hi, This is a text box</h3>
            <input type="text" placeholder="Enter Name"/>
            <h3>Sum of {a} and {b} is {a+b}</h3>
            <button onClick={()=>alert("Button Clicked")}>Click Me</button>
        </div>
    </>
    
  )
}

export default Component;