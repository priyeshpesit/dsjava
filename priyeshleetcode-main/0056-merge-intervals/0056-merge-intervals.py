class Solution:
    def merge(self, intervals: List[List[int]]) -> List[List[int]]:
        result : List[List[int]] = list()
        intervals.sort(key=lambda x:x[0])
        result.append(intervals[0])
        for idx,interval in enumerate(intervals[1:]):
            self.canbemerged(result,interval)
        return result


    def canbemerged(self,result , interval):
        previnterval = result[-1]
        previntervallast , startintervalfirst =  previnterval[-1], interval[0]
        if previntervallast >= startintervalfirst:
            result[-1] = [previnterval[0],max(interval[1],previntervallast)]

        else:
            result.append(interval)