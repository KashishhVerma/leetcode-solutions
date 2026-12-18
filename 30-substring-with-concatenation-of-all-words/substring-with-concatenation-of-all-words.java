class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result=new ArrayList<>();
        if(s==null ||words==null||words.length==0) return result;
        int wordLen=words[0].length();
        int wordCount=words.length;
        int totalLen=wordCount*wordLen;
        if(s.length()<totalLen) return result;
        Map<String,Integer> map=new HashMap<>();
        for(String w:words){
            map.put(w,map.getOrDefault(w,0)+1);
        }
        for(int offset=0;offset<wordLen;offset++){
            Map<String,Integer>windowMap=new HashMap<>();
            int left=offset;
            int right=offset;
            int match=0;
            while(right+wordLen<=s.length()){
                String word=s.substring(right,right+wordLen);
                right+=wordLen;
                if(map.containsKey(word)){
                    windowMap.put(word,windowMap.getOrDefault(word,0)+1);
                    match++;
                    while(windowMap.get(word)>map.get(word)){
                        String leftWord=s.substring(left,left+wordLen);
                        windowMap.put(leftWord,windowMap.get(leftWord)-1);
                        match--;
                        left+=wordLen;
                    }
                    if(match==wordCount){
                        result.add(left);
                        String leftWord=s.substring(left,left+wordLen);
                        windowMap.put(leftWord,windowMap.get(leftWord)-1);
                        match--;
                        left+=wordLen;
                    }
                }
                else{
                    windowMap.clear();
                    match=0;
                    left=right;
                }
            }
        }

    return result;
    }
}