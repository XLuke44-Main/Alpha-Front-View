import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import net.minecraft.client.Minecraft;

public final class FrontViewHUD extends lu {
    private final Minecraft minecraft;

    public FrontViewHUD(Minecraft minecraft, lu original) {
        super(minecraft);
        this.minecraft = minecraft;
        copyState(original, this);
    }

    private static void copyState(Object source, Object target) {
        Class<?> current = source.getClass();
        try {
            while (current != Object.class) {
                Field[] fields = current.getDeclaredFields();
                for (int i = 0; i < fields.length; i++) {
                    Field field = fields[i];
                    if (Modifier.isStatic(field.getModifiers())) {
                        continue;
                    }
                    field.setAccessible(true);
                    field.set(target, field.get(source));
                }
                current = current.getSuperclass();
            }
        } catch (Exception exception) {
            throw new IllegalStateException("", exception);
        }
    }

    public void b(int x, int y, int u, int v, int width, int height) {
        if (FrontViewState.isThirdPerson()
                && isCrosshair(x, y, u, v, width, height)) {
            return;
        }
        super.b(x, y, u, v, width, height);
    }

    private boolean isCrosshair(int x, int y, int u, int v, int width, int height) {
        if (u != 0 || v != 0 || width != 16 || height != 16) {
            return false;
        }
        iy resolution = new iy(minecraft.c, minecraft.d);
        return x == resolution.a() / 2 - 7
                && y == resolution.b() / 2 - 7;
    }
}
