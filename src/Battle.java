import java.util.*;

public class Battle {
    public static boolean counterspell(Deque<Runnable> pending){
        if(pending.isEmpty()) return false; // No spells to counter

        pending.pop();
        return true; // Successfully countered spell
    }
}
