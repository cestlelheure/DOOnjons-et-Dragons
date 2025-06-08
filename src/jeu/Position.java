package jeu;

public class Position
{
    private int x;
    private int y;

    public Position(int x, int y)
    {
        this.x = x;
        this.y = y;
    }

    public int getX()
    {
        return x;
    }

    public int getY()
    {
        return y;
    }

    public boolean equals(Object autre)
    {
        if (autre instanceof Position autrePosition)
        {
            return this.x == autrePosition.getX() && this.y == autrePosition.getY();
        }
        return false;
    }

    @Override
    public int hashCode()
    {
        return 31 * x + y;
    }

    public int distanceDe(Position autre)
    {
        return (int) Math.sqrt(Math.pow(this.x - autre.getX(), 2) + Math.pow(this.y - autre.getY(), 2));
    }
}
