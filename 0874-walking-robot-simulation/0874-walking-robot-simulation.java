class Solution {
    public int robotSim(int[] commands, int[][] obstacles) 
    {
        int directions[][]={{0,1},{1,0},{0,-1},{-1,0}};
        Set<String> obstacleSet=new HashSet<>();
        for(int[] obs: obstacles)
        {
            obstacleSet.add(obs[0]+","+obs[1]);
        }
        int x=0,y=0,directionIndex=0,maxdistance=0;
        for(int cmd: commands)
        {
            if(cmd==-1)
            {
                directionIndex=(directionIndex+1)%4;
                continue;
            }
            else if(cmd==-2)
            {
                directionIndex=(directionIndex+3)%4;
                continue;
            }
            for(int i=0;i<cmd;i++)
            {
                int nextX=x+directions[directionIndex][0];
                int nextY=y+directions[directionIndex][1];
                if(!obstacleSet.contains(nextX+","+nextY))
                {
                    x=nextX;
                    y=nextY;
                    maxdistance=Math.max(maxdistance,x*x+y*y);
                }
                else
                    break;
            }
        }
        return maxdistance;
    }
}