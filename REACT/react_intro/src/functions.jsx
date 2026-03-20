function Functions(){

    function Fun(){
        alert("This is a function component")
    }
    return(
        <>
            <Function className="button1"/>
            <button onClick={Fun}>Click Me</button>
        </>
    )
}
export default Functions;


//Arrow Function
function Function(){
    const Fun = () => {
        alert("This is a function component")
    }
    return(
        <>
            <button onClick={Fun}>Click Me</button>
        </>
    )
}