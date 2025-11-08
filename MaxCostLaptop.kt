import java.io.*
import java.math.*
import java.security.*
import java.text.*
import java.util.*
import java.util.concurrent.*
import java.util.function.*
import java.util.regex.*
import java.util.stream.*
import kotlin.collections.*
import kotlin.comparisons.*
import kotlin.io.*
import kotlin.jvm.*
import kotlin.jvm.functions.*
import kotlin.jvm.internal.*
import kotlin.ranges.*
import kotlin.sequences.*
import kotlin.text.*


/*
 * Complete the 'maxCost' function below.
 *
 * The function is expected to return an INTEGER.
 * The function accepts following parameters:
 *  1. INTEGER_ARRAY cost
 *  2. STRING_ARRAY labels
 *  3. INTEGER dailyCount
 */

fun maxCost(cost: Array<Int>, labels: Array<String>, dailyCount: Int): Int {
    // Write your code here
    var currentSum=0
    var legalCount=0
    var maxCost=0
    
    for(i in cost.indices){
        currentSum+=cost[i]
        if(labels[i]=="legal"){
            legalCount++
        }
        
        if(legalCount==dailyCount){
            maxCost=maxOf(maxCost,currentSum)
            currentSum=0
            legalCount=0
        }
    }
    return maxCost
}
fun main(args: Array<String>) {
    val costCount = readLine()!!.trim().toInt()

    val cost = Array<Int>(costCount, { 0 })
    for (i in 0 until costCount) {
        val costItem = readLine()!!.trim().toInt()
        cost[i] = costItem
    }

    val labelsCount = readLine()!!.trim().toInt()

    val labels = Array<String>(labelsCount, { "" })
    for (i in 0 until labelsCount) {
        val labelsItem = readLine()!!
        labels[i] = labelsItem
    }

    val dailyCount = readLine()!!.trim().toInt()

    val result = maxCost(cost, labels, dailyCount)

    println(result)
}
