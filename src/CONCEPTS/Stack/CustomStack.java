package CONCEPTS.Stack;

import java.util.ArrayList;
import java.util.List;

public class CustomStack<T> {

        private final List<T> stackList=new ArrayList<T>();
        private int size=-1;
        private boolean isEmpty(){return size == -1;}

        private T peek(){
           return stackList.getLast();
        }
        private T push( T ele){

            stackList.add(ele);
            size ++;
            return ele;

        }
        private T pop(){
                if(stackList.isEmpty()){throw  new RuntimeException("Stack is Empty");}
                else{
                    T ele = peek();
                    size--;
                    return ele;
                }
        }


}
