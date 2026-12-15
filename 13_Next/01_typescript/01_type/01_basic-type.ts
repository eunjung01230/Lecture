/*
    실행하고 싶으면 : npx tsx + 위치 (.\01_type\01_basic-type.ts) // = npx tsx .\01_type\01_basic-type.ts

    1. 타입 주석 
    - 변수명 뒤에 " : 타입"을 지정한다. 

    2. 타입 추론
    - 초기값을 할당하게 되면 TS가 알아서 타입을 지정한다. 
*/

let name : string = 'raccoon';
// age 뒤에 : number 작성하지 않았지만, ts가 알아서 
// 타입을 대입 연산자 뒤에 있는 값을 통해 추론한다. 
let age = 20;

// 배열
// - 타입[]      : 가장 많이 쓰이는 형태 
// - Array<타입> : 제네릭 형태로 작성할 수 있다

//let scores: number[] = [10, '20', 30]; 문자열 안됨 배열도 
let scores: number[] = [10, 20, 30];
let scores2: Array<number> = [10, 20, 30];

// 튜플 
// 길이와 각 위치의 타입이 고정이 된 배열이다. 
let person: [string, number] = ['raccoon', 20];

// 객체 타입 
// 객체 타입의 변수 선언 시 관련 속성 
// 속성명? : 선택 속성(있어도 되고, 없어도 된다)
// readonly: 읽기 전용 속성
let menu: {
    // 읽기 전용 -> 즉 함부로 값을 수정할 수 없다. 
    readonly id : number,
    name : string, 
    // 입력을 할 수도 있고, 안 한 수도 있다. 
    email?: string 
//} = {id : 1, name : 'raccoon', email: 'test@email.com'};
} = {id : 1, name : 'raccoon'};

// menu.id = 2; 수정 불가
// menu.price = 2000; 정의하지 않은 속성은 추가할 수 없다. 동적이면 키값이 계속 추가되지만 정적이라 허용 안됨 

// any / unknown 
// any : 타입 검사를 포기한다. 즉 어떤 값이든 들어갈 수 있다. 
// TS를 사용하는 이유를 포기한다. => js 처럼 동작하게 

let test : any = 'hi';
test = 20; // any는 어떠한 자료형이 와도 된다. 
console.log(test.toUpperCase()); // 대문자 변환 메서드 
// 위 출력 구문을 실행하면 컴파일 시점에는 에러가 발생하지 않지만 
// 실행 시점(런타임 시점)에 에러가 발생하게 된다. 

// unknown 
// 어떤 값이든 들어갈 수 있지만, 사용 전 타입을 확인해야 한다. 
// 안전한 any 라고 보면 좋다. 
// 외부 API 응답, json() 파싱 등의 결과처럼 타입을 미리 판단할 수 없는 경우에 
// any 대신 작성한다. 

let test2: unknown = 'hi';
// test2 = 20; 
// unknown 변수를 사용할 때 타입을 확인하지 않으면 컴파일 에러 발생 
if(typeof test2 === 'string') {
    // 해당 구역은 test2가 string이라는 것이 확실하다. 
    console.log(test2.toUpperCase());
}