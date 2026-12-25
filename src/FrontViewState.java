import org.lwjgl.opengl.GL11;
import net.minecraft.client.Minecraft;

public final class FrontViewState {
    private static int mode;
    private static boolean initialized;
    private static boolean previousView;
    private static boolean modeActive;

    private FrontViewState() {
    }

    public static boolean thirdPerson(fr settings) {
        boolean currentView = settings.x;
        if (!initialized) {
            previousView = currentView;
            initialized = true;
            return currentView;
        }
        if (currentView != previousView) {
            previousView = currentView;
            mode = (mode + 1) % 3;
            modeActive = true;
        }
        return modeActive ? mode != 0 : currentView;
    }

    public static boolean isThirdPerson() {
        return initialized && (modeActive ? mode != 0 : previousView);
    }

    public static lu wrapHud(Minecraft minecraft) {
        if (minecraft == null || minecraft.u == null) {
            return minecraft == null ? null : minecraft.u;
        }
        lu current = minecraft.u;
        if (current instanceof FrontViewHUD) {
            return current;
        }
        FrontViewHUD replacement = new FrontViewHUD(minecraft, current);
        minecraft.u = replacement;
        return replacement;
    }

    public static float cameraPitch(dm player) {
        return mode == 2 ? player.ar + 180.0F : player.ar;
    }

    public static void beginCameraRotation(float angle, float x, float y, float z) {
        if (mode == 2) {
            GL11.glRotatef(180.0F, 0.0F, 1.0F, 0.0F);
        }
        GL11.glRotatef(angle, x, y, z);
    }
}
