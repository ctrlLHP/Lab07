package it.unibo.functional.api;

/**
 * This class models a function of a single parameter as an Object.
 *
 * @param <I> the input type
 * @param <O> the output type
 */
public interface Function<I, O> {

    /**
     * Calls the function.
     *
     * @param input the input of the function
     * @return the result of the function evaluation on the provided input
     */
    // Si osservi la classe Function, che modella una singola funzione con un solo input ed un solo output di tipo arbitrario.
    // Si implementi il metodo `identity()`, che deve restituire la funzione identià
    // (ossia, che restituisce l'input passato in ingresso senza modifica alcuna)
    // tramite una classe anonima.
    // Si osservi `TestFunctionalLibrary` per trovare esempi di classi anonime che implementano function.
    // Ci si prepari a rispondere alla seguente domanda al momento della correzione:
    // > perché `identity()` è un metodo, e non una costante `public static`?

    O call(I input);

    /**
     * Returns the identity function, which returns the same object that is provided as input.
     *0
     * @param <T> the input (and output) type of the function
     * @return A new {@code Function} that implements the identity function with the provided type
     */
    static <T> Function<T, T> identity(){
        return new Function<T, T>(){
            @Override 
            public T call(T input){
                return  input;
            }        
        };
    }

}
