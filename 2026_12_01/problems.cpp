class Solution {
public:
/* 汉诺塔问题：典型的递归+分治 无非就是重复三步(假设有n个圆盘，如果n>1)：1.将上面的n-1个圆盘视作 
    一个(记作Y2)，下面的一个圆盘视作一个(记为Y1)，先Y2移到辅助圆盘 2.Y1移到目标圆盘 3.Y2移到目标圆盘*/

    void hanota(vector<int>& A, vector<int>& B, vector<int>& C) {
         remove(A.size(),A,B,C);
    }
private:
    void remove(int size,vector<int>& start, vector<int>& temp, vector<int>& target){
    /*n=1直接移*/
        if(size==1){
            target.push_back(start.back());
            start.pop_back();
            return;
        }
        /* 注意Y2移到辅助圆盘同样是一个子问题，因为只不过此时的目标圆盘变成辅助圆盘而已。原先的 
            目标圆盘变成辅助圆盘，所以这里的target和temp要互换位置 */
        remove(size-1,start,target,temp);
        target.push_back(start.back());
        start.pop_back();
        remove(size-1,temp,start,target);
    }

};