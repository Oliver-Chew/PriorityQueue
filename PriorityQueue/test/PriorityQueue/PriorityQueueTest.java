/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package PriorityQueue;

import org.junit.jupiter.api.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)//Defines the order of the tests
@TestInstance(TestInstance.Lifecycle.PER_CLASS)//Allows one instance of the class so can share state
public class PriorityQueueTest
{
    PriorityQueue pq;

    public PriorityQueueTest()
    {
        pq = new PriorityQueue();
    }

    @Test
    @Order(1)
    @DisplayName("Test 1: isEmpty(), {}")
    public void test1isEmpty()
    {
        Assertions.assertTrue(pq.isEmpty());
    }

    @Test
    @Order(2)
    @DisplayName("Test 2: pop(), {}")
    public void test2pop()
    {
        Exception exception = Assertions.assertThrows(UnsupportedOperationException.class, () ->  { pq.pop(); });
    }

    @Test
    @Order(3)
    @DisplayName("Test 3: add('1',1), {1}")
    public void test3add1()
    {
        pq.add("1",1);
        Assertions.assertArrayEquals(new String[]{"1"}, pq.asArray());
    }

    @Test
    @Order(4)
    @DisplayName("Test 4: add('4',4), {1,4}")
    public void test4add4()
    {
        pq.add("4",4);
        Assertions.assertArrayEquals(new String[]{"1","4"}, pq.asArray());
    }

    @Test
    @Order(5)
    @DisplayName("Test 5: add('5',3), {1,5,4}")
    public void test5add5()
    {
        pq.add("5",3);
        Assertions.assertArrayEquals(new String[]{"1","5","4"}, pq.asArray());
    }

    @Test
    @Order(6)
    @DisplayName("Test 6: add('2',2), {1,2,5,4}")
    public void test6add2()
    {
        pq.add("2",2);
        Assertions.assertArrayEquals(new String[]{"1","2","5","4"}, pq.asArray());
    }

    @Test
    @Order(7)
    @DisplayName("Test 7: add('3',3), {1,2,5,3,4}")
    public void test7add3()
    {
        pq.add("3",3);
        Assertions.assertArrayEquals(new String[]{"1","2","5","3","4"}, pq.asArray());
    }

    @Test
    @Order(8)
    @DisplayName("Test 8: add('6',1), {1,6,2,5,3,4}")
    public void test8add6()
    {
        pq.add("6",1);
        Assertions.assertArrayEquals(new String[]{"1","6","2","5","3","4"}, pq.asArray());
    }

    @Test
    @Order(9)
    @DisplayName("Test 9: peek, {1,6,2,5,3,4}")
    public void test9peek()
    {
        Assertions.assertEquals("1", pq.peek());
    }

    @Test
    @Order(10)
    @DisplayName("Test 10: pop, {6,2,5,3,4}")
    public void test10pop()
    {
        Assertions.assertEquals("1", pq.pop());
        Assertions.assertArrayEquals(new String[]{"6","2","5","3","4"}, pq.asArray());
    }

    @Test
    @Order(11)
    @DisplayName("Test 11: add('3',3), {6,2,5,3,3,4}")
    public void test11add3()
    {
        pq.add("3",3);
        Assertions.assertArrayEquals(new String[]{"6","2","5","3","3","4"}, pq.asArray());
    }

    @Test
    @Order(12)
    @DisplayName("Test 12: remove('1), {6,2,5,3,3,4}")
    public void test12remove1()
    {
        Exception exception = Assertions.assertThrows(IllegalArgumentException.class, () ->  { pq.remove("1"); });
    }

    @Test
    @Order(13)
    @DisplayName("Test 13: remove('3'), {6,2,5,3,4}")
    public void test13remove3()
    {
        pq.remove("3");
        Assertions.assertArrayEquals(new String[]{"6","2","5","3","4"}, pq.asArray());
    }

    @Test
    @Order(14)
    @DisplayName("Test 14: isEmpty(), false")
    public void test14isEmpty()
    {
        Assertions.assertFalse(pq.isEmpty());
    }
}
