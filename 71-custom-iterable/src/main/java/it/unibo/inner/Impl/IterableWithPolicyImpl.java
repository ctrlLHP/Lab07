    package it.unibo.inner.Impl;

    import java.util.Iterator;
    import java.util.NoSuchElementException;
    import it.unibo.inner.api.IterableWithPolicy;
    import it.unibo.inner.api.Predicate;

    public class IterableWithPolicyImpl <T> implements IterableWithPolicy <T>{
        private T[] elements;
        private Predicate<T> filter;
        public IterableWithPolicyImpl(T[]elements){
            this(elements,new Predicate<T>(){
                public boolean test(T element){
                    return true;
                }
            });
        }
        public IterableWithPolicyImpl(T[]elements,Predicate<T> filter){
            this.elements = elements;
            this.filter = filter; 
        }
        // 3. Implement the `setIterationPolicy` method so that it sets the `Predicate<T>`
        //  that will be used to filter the elements during the iteration.
        @Override
        public void setIterationPolicy(Predicate<T> filter) {
            this.filter = filter;
        }

        @Override
        public Iterator<T> iterator() {
            return new IteratorImpl();
        }
        // 4. Modify the implementation of the inner class (the `Iterator<T>` implementation)
        //  so that it uses the `Predicate<T>` to filter the elements during the iteration.
        public class IteratorImpl implements Iterator <T>{
            private int index = 0; 

            @Override
            public boolean hasNext() {
                int tempIndex = index;
                while (tempIndex < elements.length) {
                    if (filter.test(elements[tempIndex])) {
                        return true; // Trovato almeno un elemento valido
                    }
                tempIndex++;
            }
        return false; // Nessun elemento valido rimasto
            }

            @Override
            public T next() {
                // if(!hasNext()){
                //     throw new NoSuchElementException("the next value is null");
                // }else if(filter.test(elements[index])){
                //     return elements[index ++];
                // }
                // index++; 
                // return  next();
                if(!hasNext()){
                    throw new NoSuchElementException("the next value is null");
                }
                while(index<elements.length){
                    T element = elements[index];
                    index++;
                    if(filter.test(element)){
                        return element;
                    }              
                }   
                throw new NoSuchElementException("There aren't good values");
            }

        }
    }
