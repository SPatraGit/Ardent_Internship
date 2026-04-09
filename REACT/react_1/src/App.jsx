import { useState } from 'react'
import './App.css'
import Navbar from './components/Navbar';
import { BrowserRouter, Routes, Route } from "react-router-dom";
import Carousel from './components/Carousel';

function App() {
  

  return (
    <>
    <div>
        <BrowserRouter>
            <Navbar/>
           
            <Routes>
              <Route exact path="/" element={'Home'}/>
              <Route exact path="/About" element={'About'}/>
              <Route exact path="/Contact" element={'Contact'}/>
            </Routes>
        </BrowserRouter>
         <Carousel/>
      </div>
    </>
  )
}

export default App
