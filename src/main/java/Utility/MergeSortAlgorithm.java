package Utility;
import java.util.function.BiFunction;

/**
*
* @author Justin Chan Lok Hang 
* 
*/
public class MergeSortAlgorithm{
    public static<T> T[] merge(T arr1[],T arr2[],BiFunction<T,T,Boolean>comparisonFunction)
    {
        T[] newArray=(T[])new Object[arr1.length+arr2.length];
        
        int indexForArr1=0;
        int indexForArr2=0;
        int indexForNewArray = 0;
        
        boolean hasAddedAllElementsAtArr1 = indexForArr1==arr1.length;
        boolean hasAddedAllElementsAtArr2 = indexForArr2==arr2.length;
        
        while (!hasAddedAllElementsAtArr1 && !hasAddedAllElementsAtArr2){
            
            if (comparisonFunction.apply(arr1[indexForArr1], arr2[indexForArr2])==true){
                newArray[indexForNewArray]=arr1[indexForArr1];
                indexForArr1+=1;
                hasAddedAllElementsAtArr1=indexForArr1==arr1.length;
            } else{
                newArray[indexForNewArray]=arr2[indexForArr2];
                indexForArr2+=1;
                hasAddedAllElementsAtArr2=indexForArr2==arr2.length;
            }
            indexForNewArray+=1;
        }
       
        if (!hasAddedAllElementsAtArr1){
            //Add all the remaining elements at arr1.
            while (indexForArr1<arr1.length){
                newArray[indexForNewArray] = arr1[indexForArr1];
                indexForArr1+=1;
                indexForNewArray+=1;
            }
        }
        
        if (!hasAddedAllElementsAtArr2){
            //Add all the remaining elements at arr2.
            while (indexForArr2<arr2.length){
                newArray[indexForNewArray] = arr2[indexForArr2];
                indexForArr2+=1;
                indexForNewArray+=1;
            }
        }
        
       
        return newArray;
    }
    
    /*
    Performs a merge sort on array from startIndex to endIndex
    */
    public static<T> T[] mergeSort(T[] array, int startIndex, int endIndex,BiFunction<T,T,Boolean> comparisonFunction){
        
        if (array.length==0){
            return array;
        }
        
        if (startIndex==endIndex){
            T[] newArray=(T[])new Object[1];
            newArray[0]=array[startIndex];
            return newArray;
        }
        
        int middleIndex=(startIndex+endIndex)/2;
        
        T[] array1 = MergeSortAlgorithm.mergeSort(array,startIndex,middleIndex, comparisonFunction);
        T[] array2 = MergeSortAlgorithm.mergeSort(array,middleIndex+1,endIndex, comparisonFunction);
        
        return merge(array1,array2,comparisonFunction);
    }
 
    public static<T> T[] mergeSort(T[] array,BiFunction<T,T,Boolean> comparisonFunction){
        return mergeSort(array,0,array.length-1,comparisonFunction);
    }
  }
  

    
