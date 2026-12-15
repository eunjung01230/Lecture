
import { useEffect, useState } from 'react';

export default function Artwork() {

    const [artworks, setArtworks] = useState([]);
    const [error, setError] = useState('');

    useEffect(() => {
        async function loadArtworks() {
            try {
                // Vite Proxy를 이용한 API 요청
                const res = await fetch(
                    '/art-api/api/v1/artworks'
                );

                // API 응답 상태 확인
                console.log('응답 상태:', res.status);

                if (!res.ok) {
                    throw new Error(`API 오류: ${res.status}`);
                }

                const json = await res.json();

                console.log('전체 데이터:', json);
                console.log('작품 목록:', json.data);

                setArtworks(json.data);

            } catch (err) {
                console.error(err);
                setError(err.message);
            }
        }

        loadArtworks();
    }, []);

    return (
        <>
            <h1>명화 도감</h1>

            <p>작품 수: {artworks.length}개</p>

            {error && <p>오류: {error}</p>}

            {artworks.map(artwork => (
                <div key={artwork.id}>
                    <h2>{artwork.title}</h2>
                    <p>{artwork.artist_display}</p>
                </div>
            ))}
        </>
    );
}
