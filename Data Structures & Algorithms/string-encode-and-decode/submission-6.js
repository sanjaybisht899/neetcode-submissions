class Solution {
    /**
     * @param {string[]} strs
     * @returns {string}
     */
    encode(strs) {
        let str =`[`;
        for(let i=0; i<strs.length;i++){
            let tmp;
            if(i===strs.length-1){
                tmp = ``+`"`+strs[i]+`"`;
            }
            else{
                tmp = ``+`"`+strs[i]+`"`+`,`
            }
            str+=tmp;
        }
        str+=`]`
        return str;
    }

    

    /**
     * @param {string} str
     * @returns {string[]}
     */
    decode(s) {
        if(s=="[]"){
            return []
        }
        let x = s.slice(1,s.length-1).split(`",`)
        let result = []

        for(let i=0;i<x.length;i++){
            if(i === x.length-1){
                result.push(x[i].slice(1,x[i].length-1))
            }
            else{
                result.push(x[i].slice(1))
            }
        }
        return result;
    }
}
