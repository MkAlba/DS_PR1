package edu.uoc.ds.adt;

import edu.uoc.ds.adt.sequential.Queue;
import edu.uoc.ds.traversal.Iterator;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayDeque;

import static org.junit.Assert.*;

public class PR1StackTest {

    PR1Stack pr1q;
    //Importem la classe nova creada
    PR1Function function;

    private void fillStack() {
        for (Integer x = 0; x < 15; x++) {
            pr1q.push(function.v(x));
        }
    }

    @Before
    public void setUp() {
        this.pr1q = new PR1Stack();

        //Executem un cop quan la classe s'inicialitza
        this.function = new PR1Function();
        assertNotNull(this.pr1q.getStack());
        this.fillStack();

    }

    @After
    public void release() {
        this.pr1q = null;

        //fem que s'executi sempre després de cada mètode de prova
        this.function = null;
    }


    @org.junit.Test
    public void stackTest() {

        assertEquals(this.pr1q.CAPACITY, this.pr1q.getStack().size());

        Assert.assertEquals(Integer.valueOf(240), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(210), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(182), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(156), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(132), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(110), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(90), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(72), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(56), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(42), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(30), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(20), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(12), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(6), pr1q.pop());
        Assert.assertEquals(Integer.valueOf(2), pr1q.pop());
        assertEquals(0, this.pr1q.getStack().size());
    }

}
