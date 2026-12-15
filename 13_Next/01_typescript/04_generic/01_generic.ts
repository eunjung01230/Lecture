/*
    Generic(제네릭)

    기본 문법 
    function 함수명<T> (value: T) : T {}
    - 함수 호출 시 전달되는 값에 따라 T가 결정이 된다.
*/

function test<T>(value: T) : T{
    return value;
}

// 타입 주석으로 타입을 명시 
const num = test<number>(10);
//const str = test<string>('raccoon');
// 타입 추론으로 전달되는 값을 통해 TS가 타입을 추론 
const str = test('raccoon');

// 타입 별칭 
type Member = {
    id: number, 
    name: string
}

/* 
 Java에서의 List<MemberDTO>와 같은 의미 
*/

const memberList: Member[] = [
    {id: 1, name: 'raccoon'},
    {id: 2, name: 'tiger'}
];

function getFirst<T>(list: T[]) : T {
    return list[0];
}

console.log(getFirst<Member>(memberList));
