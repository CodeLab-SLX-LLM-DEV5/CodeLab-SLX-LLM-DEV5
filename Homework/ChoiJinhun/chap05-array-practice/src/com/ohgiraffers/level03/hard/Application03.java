package com.ohgiraffers.level03.hard;

import java.util.Arrays;

public class Application03 {

    public static void main(String[] args) {

        /* Q3. 배열의 얕은 복사(shallow copy)와 깊은 복사(deep copy) 의 차이를 직접 비교하세요.
         *
         *  복습 포인트:
         *  - 얕은복사와 깊은복사의 개념을 이해할 수 있다.
         *  - 깊은복사의 방법을 숙지하고 적용할 수 있다.
         *
         *  조건:
         *   ① int[] origin = {1, 2, 3}; 을 준비한다.
         *
         *   ② [얕은 복사] int[] shallow = origin; 으로 같은 배열을 가리키게 한 뒤,
         *      shallow[0] = 99; 로 값을 바꾼다.
         *      origin[0] 도 함께 바뀌었는지 확인하기 위해 origin 을 출력한다.
         *
         *   ③ [깊은 복사] int[] deep = new int[origin.length];
         *      반복문으로 origin 의 각 요소를 deep 으로 복사한 뒤, deep[0] = 0; 으로 값을 바꾼다.
         *      origin 이 영향받지 않았음을 확인하기 위해 origin 을 다시 출력한다.
         *
         * -- 출력 예시 --
         * [얕은 복사] origin : [99, 2, 3]
         * [깊은 복사] origin : [99, 2, 3]
         * [깊은 복사] deep : [0, 2, 3]
         * */

        int[] origin = {1, 2, 3};

        /* ② 얕은 복사 — 두 변수가 같은 배열을 가리킴 */
        int[] shallow = origin;
        shallow[0] = 99;
        System.out.println("[얕은 복사] origin : " + Arrays.toString(origin));

        /* ③ 깊은 복사 — 새 배열에 값을 옮겨 담음 */
        int[] deep = new int[origin.length];
        for (int i = 0; i < origin.length; i++) {
            deep[i] = origin[i];
        }
        deep[0] = 0;
        System.out.println("[깊은 복사] origin : " + Arrays.toString(origin));
        System.out.println("[깊은 복사] deep : " + Arrays.toString(deep));

        /* 설명. 얕은 복사 vs 깊은 복사
         *  - 얕은 복사: 참조(주소)만 복사된다. 결국 두 변수가 같은 배열을 가리키게 되어
         *    한쪽 수정이 다른 쪽에도 영향을 준다.
         *  - 깊은 복사: 새 배열을 만들고 각 요소 값을 옮겨 담는다.
         *    두 배열이 독립적이라 한쪽 수정은 다른 쪽에 영향이 없다.
         *  Java 가 제공하는 다양한 깊은 복사 방법:
         *    - 반복문으로 직접 복사
         *    - System.arraycopy(src, 0, dest, 0, length)
         *    - Arrays.copyOf(src, length)
         *    - src.clone()
         * */
    }
}
