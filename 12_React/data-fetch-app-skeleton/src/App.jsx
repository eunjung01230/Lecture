
import { BrowserRouter, Routes, Route } from 'react-router-dom';
import Layout from './layouts/Layout';
import Main from './pages/Main';
import Error404 from './errors/Error404';

import Props from './chap/01_props';
import State from './chap/02_state';
import Event from './chap/03_event';
import Iteration from './chap/04_iteration';
import Effect from './chap/05_useEffect';
import Fetch from './chap/06_fetch';
import Pokemon from './chap/07_pokemon';

// 명화 도감 추가
import Artwork from './chap/07-1_art_muse';

function App() {
    return (
        <BrowserRouter>
            <Routes>
                <Route path="/" element={<Layout/>}>
                    <Route index element={<Main/>}/>
                    <Route path="props" element={<Props/>}/>
                    <Route path="state" element={<State/>}/>
                    <Route path="event" element={<Event/>}/>
                    <Route path="iteration" element={<Iteration/>}/>
                    <Route path="effect" element={<Effect/>}/>
                    <Route path="fetch" element={<Fetch/>}/>
                    <Route path="pokemon" element={<Pokemon/>}/>

                    {/* 명화 도감 경로 추가 */}
                    <Route path="artwork" element={<Artwork/>}/>

                </Route>
                <Route path="*" element={<Error404/>}/>
            </Routes>
        </BrowserRouter>
    );
}

export default App;
