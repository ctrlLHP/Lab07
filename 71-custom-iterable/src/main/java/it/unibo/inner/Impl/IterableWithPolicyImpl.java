package it.unibo.inner.Impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

import it.unibo.inner.api.IterableWithPolicy;
import it.unibo.inner.api.Predicate;

public class IterableWithPolicyImpl <T> implements IterableWithPolicy <T>{
    private List<T> elements;
    public IterableWithPolicyImpl(T[]elements){
        this.elements = new ArrayList<>(Arrays.asList(elements));
    }
    @Override
    public void setIterationPolicy(Predicate filter) {
        
    }

    @Override
    public Iterator iterator() {
        return null;
    }
    public class IteratorImpl <T>implements Iterator <T>{
        private List<T> e; 
        public IteratorImpl(List <T>list){
            e = new ArrayList<>(list);
        }
        @Override
        public boolean hasNext() {
            
            return false;
        }

        @Override
        public T next() {
            return null;
        }

    }
}
