# 자바 수업 자료

학생이 전달한 "절대Java" 교재 슬라이드(Ch01~Ch08, Ch11)를 기준으로 정리한 자료예요.

## 폴더 구조
```
자바
├ 환경설정    설치 가이드, Windows 자동 설치 파일
├ 강의노트    장별 이론 정리
├ 문제집      장별 연습문제 (문제만)
└ src
   ├ ch01 ~ ch08, ch11    교재 실습예제
   └ chXX/practice        연습문제 정답
```

## 수업 진행 순서
1. 강의노트로 개념 설명
2. `src/chXX`의 실습예제를 번호 순서대로 실행
3. 문제집 풀이 후 `practice`의 정답과 비교

## 실행 방법
처음이라면 [학생 설치 가이드](환경설정/학생_설치가이드.md)를 먼저 따라 해요.

**VS Code** : "Extension Pack for Java" 확장을 설치하고 **`자바` 폴더 자체를 열어요**(파일 → 폴더 열기).
파일을 열고 main 위의 Run을 누르면 실행돼요. 입력은 아래쪽 터미널에 해요.

**Eclipse** : Java Project를 새로 만들고 `src` 안의 `ch01` 같은 폴더를 프로젝트의 `src`로 복사해요.
파일 인코딩은 UTF-8로 설정해요.

**터미널** : `자바` 폴더에서
```
javac -encoding UTF-8 -d bin src/ch03/operator/BasicOp.java
java -cp bin ch03.operator.BasicOp
```
다른 클래스를 함께 쓰는 예제는 `-sourcepath src`를 추가해요.

## 교재 원본과 다른 점
- 장별로 구분하려고 패키지 앞에 `ch03.` 같은 장 번호를 붙였어요. 예) `operator` → `ch03.operator`
- 교재에서 패키지가 없던 7·8장 예제는 주제별 패키지로 나눴어요.
- 이름이 겹치는 예제(5-1, 6-2, 8-7·8-8, 8-14~8-16)는 패키지를 나눴어요.
- 11장 예제의 파일 경로는 `src/basicio` → `src/ch11/basicio`로 바꿨어요.
- 8-5는 원래 컴파일되지 않는 예제라 해당 줄을 주석 처리했어요.
- 슬라이드에 적힌 결과와 실제 결과가 다른 예제는 파일 위쪽에 `참고`로 적어 두었어요.

## Ch01. 자바소개와 개발환경
[강의노트](강의노트/Ch01_자바소개와_개발환경.md) · [문제집](문제집/Ch01_문제.md)

| 예제 | 내용 | 파일 |
|---|---|---|
| 1-1 | 첫 자바 프로그램 | [HelloJava](src/ch01/HelloJava.java) |

## Ch02. 자바 프로그래밍 기초
[강의노트](강의노트/Ch02_자바_프로그래밍_기초.md) · [문제집](문제집/Ch02_문제.md)

| 예제 | 내용 | 파일 |
|---|---|---|
| 2-1 | 자바의 클래스 구조 | [HelloProgramming](src/ch02/programming/basic/HelloProgramming.java) |
| 2-2 | 문장과 주석 | [HelloTestament](src/ch02/programming/basic/HelloTestament.java) |
| 2-3 | 상수와 그 표현 방법(리터럴) | [HelloLiterals](src/ch02/programming/basic/HelloLiterals.java) |
| 2-4 | 문자와 특수 문자 | [HelloLiterals1](src/ch02/programming/basic/HelloLiterals1.java) |
| 2-5 | 변수 선언과 초기화 | [HelloVar](src/ch02/programming/basic/HelloVar.java) |
| 2-6 | 필드와 지역변수의 초기 값 | [HelloDefaultValue](src/ch02/programming/basic/HelloDefaultValue.java) |
| 2-7 | Scanner로 다양한 자료형 입력 | [HelloInput](src/ch02/programming/io/HelloInput.java) |
| 2-8 | System.in / out / err | [HelloStdIO](src/ch02/programming/io/HelloStdIO.java) |
| 2-9 | printf()의 형식 지정자 | [HelloSimplePrintf](src/ch02/programming/io/HelloSimplePrintf.java) |
| 2-10 | printf()와 format() | [HelloPrintFormat](src/ch02/programming/io/HelloPrintFormat.java) |
| 2-11 | import 문장 사용 | [HelloOutput](src/ch02/programming/io/HelloOutput.java) |

## Ch03. 연산자와 조건
[강의노트](강의노트/Ch03_연산자와_조건.md) · [문제집](문제집/Ch03_문제.md)

| 예제 | 내용 | 파일 |
|---|---|---|
| 3-1 | 대입·산술·복합 대입 연산자 | [BasicOp](src/ch03/operator/BasicOp.java) |
| 3-2 | 증가와 감소 연산자 | [IncDecOp](src/ch03/operator/IncDecOp.java) |
| 3-3 | 조건 연산자 ? : | [CondOP](src/ch03/operator/CondOP.java) |
| 3-4 | 관계 연산자 | [RelationOP](src/ch03/operator/RelationOP.java) |
| 3-5 | 논리 연산자 | [LogicalOP](src/ch03/operator/LogicalOP.java) |
| 3-6 | 비트 논리 연산자 | [BitLogicalOP](src/ch03/operator/BitLogicalOP.java) |
| 3-7 | 비트 이동 연산자 | [BitShiftOP](src/ch03/operator/BitShiftOP.java) |
| 3-8 | 비트 연산과 XOR 응용 | [BitComp](src/ch03/operator/BitComp.java) |
| 3-9 | 비트 마스크로 특정 비트 읽기 | [BitMask](src/ch03/operator/BitMask.java) |
| 3-10 | 자동 형변환과 명시적 형변환 | [TypeCast](src/ch03/operator/TypeCast.java) |
| 3-11 | 연산자 우선순위 | [PriorityOP](src/ch03/operator/PriorityOP.java) |
| 3-12 | 산술 연산의 주의점 | [DivideByZero](src/ch03/operator/DivideByZero.java) |
| 3-13 | 조건에 따른 if | [WeatherIf](src/ch03/control/ifcondition/WeatherIf.java) |
| 3-14 | if-else | [ScoreIfelse](src/ch03/control/ifcondition/ScoreIfelse.java) |
| 3-15 | 연속 조건 if-else if | [GradeIfelse](src/ch03/control/ifcondition/GradeIfelse.java) |
| 3-16 | 중첩 if | [NestedIf](src/ch03/control/ifcondition/NestedIf.java) |
| 3-17 | switch로 사칙연산 선택 | [BasicSwitch](src/ch03/control/switchcondition/BasicSwitch.java) |
| 3-18 | case를 묶어 분기 계산 | [BreakSwitch](src/ch03/control/switchcondition/BreakSwitch.java) |
| 3-19 | 문자열을 사용하는 switch | [StringSwitch](src/ch03/control/switchcondition/StringSwitch.java) |

## Ch04. 반복과 배열
[강의노트](강의노트/Ch04_반복과_배열.md) · [문제집](문제집/Ch04_문제.md)

| 예제 | 내용 | 파일 |
|---|---|---|
| 4-1 | 1에서 10까지 출력하는 while | [While](src/ch04/control/loop/While.java) |
| 4-2 | 1에서 10까지 출력하는 do while | [Dowhile](src/ch04/control/loop/Dowhile.java) |
| 4-3 | 여러 형태의 for | [For](src/ch04/control/loop/For.java) |
| 4-4 | 2단에서 5단까지 구구단 | [Nestedfor](src/ch04/control/loop/Nestedfor.java) |
| 4-5 | 7에서 반복을 종료하는 break | [Break](src/ch04/control/loop/Break.java) |
| 4-6 | 3의 배수만 건너뛰는 continue | [Continue](src/ch04/control/loop/Continue.java) |
| 4-7 | 배열 선언·생성과 length | [ArrayDeclaration](src/ch04/array/basic/ArrayDeclaration.java) |
| 4-8 | 배열 원소 접근과 범위 오류 | [ArrayBasic](src/ch04/array/basic/ArrayBasic.java) |
| 4-9 | 배열 초기화 | [ArrayInit](src/ch04/array/basic/ArrayInit.java) |
| 4-10 | 선언 이후 초기화와 재대입 | [ArrayInit2](src/ch04/array/basic/ArrayInit2.java) |
| 4-11 | System.arraycopy()와 for-each | [Arraycopy](src/ch04/array/basic/Arraycopy.java) |
| 4-12 | 이차원 배열 원소 참조 | [MultiDimArray](src/ch04/array/basic/MultiDimArray.java) |
| 4-13 | 래기드 배열과 이차원 배열 초기화 | [MultiDimArrayInit](src/ch04/array/basic/MultiDimArrayInit.java) |
| 4-14 | 문자열 배열과 중첩 for-each | [UsingArray](src/ch04/array/basic/UsingArray.java) |
| 4-15 | 입력한 크기로 배열 생성 | [ArraySum](src/ch04/array/app/ArraySum.java) |
| 4-16 | 명령행 인자 출력 | [Command](src/ch04/array/app/Command.java) |

## Ch05. 객체지향과 클래스
[강의노트](강의노트/Ch05_객체지향과_클래스.md) · [문제집](문제집/Ch05_문제.md)

| 예제 | 내용 | 파일 |
|---|---|---|
| 5-1 | CreditCard 객체 생성과 필드 사용 | [CreditCard](src/ch05/obj/basic1/CreditCard.java) |
| 5-2 | CreditCard의 필드와 메소드 | [CreditCard](src/ch05/obj/basic/CreditCard.java) |
| 5-3 | 객체의 필드·메소드 참조와 접근 제한 | [CreditCardTest](src/ch05/obj/basic/CreditCardTest.java) |
| 5-4 | Getter/Setter 구현 | [CreditCard](src/ch05/obj/setter/CreditCard.java) |
| 5-5 | Getter/Setter 호출 | [CreditCardTest](src/ch05/obj/setter/CreditCardTest.java) |
| 5-6 | 생성자를 이용한 초기화 | [Student](src/ch05/obj/constructor/Student.java) |
| 5-7 | 기본 생성자와 인자 생성자 | [Student](src/ch05/obj/defaultconstructor/Student.java) |
| 5-8 | 생성자 오버로딩 | [CreditCard](src/ch05/obj/constructor/CreditCard.java) |
| 5-9 | this()로 다른 생성자 호출 | [Account](src/ch05/obj/constructor/Account.java) |
| 5-10 | 클래스 설계 종합 예 | [Car](src/ch05/obj/constructor/Car.java) |
| 5-11 | 정적 필드 PI | [Circle](src/ch05/obj/basic/Circle.java) |
| 5-12 | 지역변수 final | [Const](src/ch05/obj/basic/Const.java) |
| 5-13 | static final 상수 | [Circle](src/ch05/obj/fields/Circle.java) |

## Ch06. 상속과 다형성
[강의노트](강의노트/Ch06_상속과_다형성.md) · [문제집](문제집/Ch06_문제.md)

| 예제 | 내용 | 파일 |
|---|---|---|
| 6-1 | 상위 클래스 Vehicle | [Vehicle](src/ch06/inheritance/basic/Vehicle.java) |
| 6-2 | Vehicle을 상속한 Motor | [Motor](src/ch06/inheritance/basic1/Motor.java) |
| 6-3 | this와 super로 필드 구분 | [Motor](src/ch06/inheritance/basic/Motor.java) |
| 6-4 | 생성자를 구현한 Vehicle | [Vehicle](src/ch06/inheritance/constructor/Vehicle.java) |
| 6-5 | super(...)로 상위 생성자 호출 | [Motor](src/ch06/inheritance/constructor/Motor.java) |
| 6-6 | 은행계좌 상위 클래스 | [Account](src/ch06/inheritance/access/Account.java) |
| 6-7 | 같은 패키지의 하위 클래스 | [SavingAccount](src/ch06/inheritance/access/SavingAccount.java) |
| 6-8 | 같은 패키지의 비하위 클래스 | [AccountTest](src/ch06/inheritance/access/AccountTest.java) |
| 6-9 | 다른 패키지의 하위 클래스 | [CheckAccount](src/ch06/inheritance/control/CheckAccount.java) |
| 6-10 | 다른 패키지의 비하위 클래스 | [CheckTest](src/ch06/inheritance/control/CheckTest.java) |
| 6-11 | 다형성 예제의 상위 클래스 | [Person](src/ch06/inheritance/typecast/Person.java) |
| 6-12 | Person을 상속한 Faculty | [Faculty](src/ch06/inheritance/typecast/Faculty.java) |
| 6-13 | Faculty를 상속한 Staff | [Staff](src/ch06/inheritance/typecast/Staff.java) |
| 6-14 | 참조형의 업 캐스팅 | [UpCasting](src/ch06/inheritance/typecast/UpCasting.java) |
| 6-15 | 참조형의 다운 캐스팅 | [DownCasting](src/ch06/inheritance/typecast/DownCasting.java) |
| 6-16 | instanceof로 안전한 형 변환 | [Instanceof](src/ch06/inheritance/typecast/Instanceof.java) |
| 6-17 | 상속 계층과 instanceof 결과 | [Fruit](src/ch06/inheritance/typecast/Fruit.java) |
| 6-18 | 오버라이딩을 위한 상위 클래스 | [Person](src/ch06/inheritance/overriding/Person.java) |
| 6-19 | Faculty의 printInfo() 오버라이딩 | [Faculty](src/ch06/inheritance/overriding/Faculty.java) |
| 6-20 | Staff의 재정의와 super 호출 | [Staff](src/ch06/inheritance/overriding/Staff.java) |
| 6-21 | 오버라이딩과 동적 바인딩 | [Overriding](src/ch06/inheritance/overriding/Overriding.java) |
| 6-22 | add() 메소드 오버로딩 | [Sum](src/ch06/inheritance/overloading/Sum.java) |
| 6-23 | 정적/비정적 메소드 오버로딩 | [MyMath](src/ch06/inheritance/overloading/MyMath.java) |
| 6-24 | 추상 클래스 Shape | [Shape](src/ch06/inheritance/abstractinterface/Shape.java) |
| 6-25 | draw()를 구현한 Circle | [Circle](src/ch06/inheritance/abstractinterface/Circle.java) |
| 6-26 | draw()를 구현한 Rectangle | [Rectangle](src/ch06/inheritance/abstractinterface/Rectangle.java) |
| 6-27 | Shape 배열과 다형적 호출 | [Abstract](src/ch06/inheritance/abstractinterface/Abstract.java) |
| 6-28 | 인터페이스 Connectable | [Connectable](src/ch06/inheritance/abstractinterface/Connectable.java) |
| 6-29 | 공통 추상 클래스 Device | [Device](src/ch06/inheritance/abstractinterface/Device.java) |
| 6-30 | 상속 + 인터페이스 구현 | [HPPrinter](src/ch06/inheritance/abstractinterface/HPPrinter.java) |
| 6-31 | 상속 + 인터페이스 구현 | [USBMemory](src/ch06/inheritance/abstractinterface/USBMemory.java) |
| 6-32 | Device 배열과 Connectable 캐스팅 | [InterfaceTest](src/ch06/inheritance/abstractinterface/InterfaceTest.java) |

## Ch07. 자바의 다양한 클래스
[강의노트](강의노트/Ch07_자바의_다양한_클래스.md) · [문제집](문제집/Ch07_문제.md)

| 예제 | 내용 | 파일 |
|---|---|---|
| 7-1 | Object와 Math | [ObjectMath](src/ch07/javalang/ObjectMath.java) |
| 7-2 | Integer 래퍼 클래스 | [WrapperInteger](src/ch07/javalang/WrapperInteger.java) |
| 7-3 | 박싱과 언박싱 | [BoxingUnboxing](src/ch07/javalang/BoxingUnboxing.java) |
| 7-4 | Character 클래스 | [WrapperCharacter](src/ch07/javalang/WrapperCharacter.java) |
| 7-5 | String 메소드 활용 | [StringInfo](src/ch07/javalang/StringInfo.java) |
| 7-6 | StringBuffer로 문자열 수정 | [StringBufferInfo](src/ch07/javalang/StringBufferInfo.java) |
| 7-7 | Random으로 난수 생성 | [RandomTest](src/ch07/javautil/RandomTest.java) |
| 7-8 | StringTokenizer 활용 | [StringTokenizerTest](src/ch07/javautil/StringTokenizerTest.java) |
| 7-9 | Date와 DateFormat | [DateTest](src/ch07/javautil/DateTest.java) |
| 7-10 | Calendar 사용 | [CalendarTest](src/ch07/javautil/CalendarTest.java) |
| 7-11 | GregorianCalendar 사용 | [GregorianCalendarTest](src/ch07/javautil/GregorianCalendarTest.java) |
| 7-12 | LinkedList 순회와 삽입 | [LinkedListTest](src/ch07/collection/LinkedListTest.java) |
| 7-13 | Vector 사용 | [VectorTest](src/ch07/collection/VectorTest.java) |
| 7-14 | HashSet 집합 연산 | [HashSetTest](src/ch07/collection/HashSetTest.java) |
| 7-15 | HashMap 키-값 저장과 순회 | [HashMapTest](src/ch07/collection/HashMapTest.java) |
| 7-16 | 제네릭 클래스 | [MyContainer](src/ch07/generics/MyContainer.java) |
| 7-17 | 제네릭 메소드 | [MyGenerics](src/ch07/generics/MyGenerics.java) |
| 7-18 | 열거형과 switch/values() | [EnumTest](src/ch07/enumeration/EnumTest.java) |

## Ch08. 예외처리와 스레드
[강의노트](강의노트/Ch08_예외처리와_스레드.md) · [문제집](문제집/Ch08_문제.md)

| 예제 | 내용 | 파일 |
|---|---|---|
| 8-1 | NullPointerException 발생 | [ExceptionType1](src/ch08/exception/ExceptionType1.java) |
| 8-2 | 배열 범위 예외 발생 | [ExceptionType2](src/ch08/exception/ExceptionType2.java) |
| 8-3 | try-catch-finally | [ExceptionHandling](src/ch08/exception/ExceptionHandling.java) |
| 8-4 | 여러 catch 블록 | [ExceptionCatch](src/ch08/exception/ExceptionCatch.java) |
| 8-5 | 체크 예외를 처리하지 않은 경우 | [CheckedException](src/ch08/exception/CheckedException.java) |
| 8-6 | try-catch로 체크 예외 처리 | [TryCheckedException](src/ch08/exception/TryCheckedException.java) |
| 8-7 | main()에서 throws 선언 | [PropagateCheckedException](src/ch08/exception/propagate1/PropagateCheckedException.java) |
| 8-8 | main()까지 전달된 체크 예외 | [PropagateCheckedException](src/ch08/exception/propagate2/PropagateCheckedException.java) |
| 8-9 | 사용자 정의 예외 | [MyExceptionTest](src/ch08/exception/MyExceptionTest.java) |
| 8-10 | Thread 상속 | [SimpleThread](src/ch08/thread/SimpleThread.java) |
| 8-11 | 두 개의 스레드를 동시에 실행 | [ThreadTest](src/ch08/thread/ThreadTest.java) |
| 8-12 | Runnable 구현 | [SumThread](src/ch08/thread/SumThread.java) |
| 8-13 | 스레드 상태와 우선순위 | [ThreadState](src/ch08/thread/ThreadState.java) |
| 8-14 | 동기화하지 않은 공유 계좌 | [SyncTest](src/ch08/thread/sync1/SyncTest.java) |
| 8-15 | synchronized로 공유 계좌 보호 | [SyncTest](src/ch08/thread/sync2/SyncTest.java) |
| 8-16 | wait()/notifyAll() | [SyncTest](src/ch08/thread/sync3/SyncTest.java) |

## Ch11. 입출력과 네트워크
[강의노트](강의노트/Ch11_입출력과_네트워크.md) · [문제집](문제집/Ch11_문제.md)

| 예제 | 내용 | 파일 |
|---|---|---|
| 11-1 | 바이트 배열 입출력과 대문자 변환 | [ByteArrayIO](src/ch11/basicio/ByteArrayIO.java) |
| 11-2 | 파일 내용을 읽어 콘솔에 출력 | [ReadFiles](src/ch11/basicio/ReadFiles.java) |
| 11-3 | 파일 복사 | [WriteFiles](src/ch11/basicio/WriteFiles.java) |
| 11-4 | 버퍼링을 사용한 파일 입출력 | [BufferedStream](src/ch11/basicio/BufferedStream.java) |
| 11-5 | FileReader / FileWriter | [MyFileReaderWriter](src/ch11/basicio/MyFileReaderWriter.java) |
| 11-6 | InputStreamReader + BufferedReader | [MyInputStreamReader](src/ch11/basicio/MyInputStreamReader.java) |
| 11-7 | 다양한 File 메소드 | [FileInfo](src/ch11/basicio/FileInfo.java) |
| 11-8 | 새 파일 생성 | [CreateFile](src/ch11/basicio/CreateFile.java) |

