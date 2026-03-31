package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.util.Log;
import android.view.Display;
import android.view.DisplayCutout;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class mg3 implements jg3 {
    public static final mg3 a = new mg3();
    private static final String b;

    static {
        String simpleName = mg3.class.getSimpleName();
        k61.d(simpleName, "WindowMetricsCalculatorC…at::class.java.simpleName");
        b = simpleName;
    }

    private mg3() {
    }

    private final DisplayCutout f(Display display) {
        try {
            Constructor<?> constructor = Class.forName("android.view.DisplayInfo").getConstructor(null);
            constructor.setAccessible(true);
            Object newInstance = constructor.newInstance(null);
            Method declaredMethod = display.getClass().getDeclaredMethod("getDisplayInfo", newInstance.getClass());
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(display, newInstance);
            Field declaredField = newInstance.getClass().getDeclaredField("displayCutout");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(newInstance);
            if (kg3.a(obj)) {
                return lg3.a(obj);
            }
        } catch (ClassNotFoundException e) {
            Log.w(b, e);
        } catch (IllegalAccessException e2) {
            Log.w(b, e2);
        } catch (InstantiationException e3) {
            Log.w(b, e3);
        } catch (NoSuchFieldException e4) {
            Log.w(b, e4);
        } catch (NoSuchMethodException e5) {
            Log.w(b, e5);
        } catch (InvocationTargetException e6) {
            Log.w(b, e6);
        }
        return null;
    }

    private final int g(Context context) {
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            return resources.getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private final void i(Activity activity, Rect rect) {
        activity.getWindowManager().getDefaultDisplay().getRectSize(rect);
    }

    public ig3 a(Activity activity) {
        k61.e(activity, "activity");
        int i = Build.VERSION.SDK_INT;
        return new ig3(i >= 30 ? q2.a.a(activity) : i >= 29 ? e(activity) : i >= 28 ? d(activity) : i >= 24 ? c(activity) : b(activity));
    }

    public final Rect b(Activity activity) {
        int i;
        k61.e(activity, "activity");
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        k61.d(defaultDisplay, "defaultDisplay");
        Point h = h(defaultDisplay);
        Rect rect = new Rect();
        int i2 = h.x;
        if (i2 == 0 || (i = h.y) == 0) {
            defaultDisplay.getRectSize(rect);
            return rect;
        }
        rect.right = i2;
        rect.bottom = i;
        return rect;
    }

    public final Rect c(Activity activity) {
        k61.e(activity, "activity");
        Rect rect = new Rect();
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        defaultDisplay.getRectSize(rect);
        if (!n2.a.a(activity)) {
            k61.d(defaultDisplay, "defaultDisplay");
            Point h = h(defaultDisplay);
            int g = g(activity);
            int i = rect.bottom;
            if (i + g == h.y) {
                rect.bottom = i + g;
                return rect;
            }
            int i2 = rect.right;
            if (i2 + g == h.x) {
                rect.right = i2 + g;
            }
        }
        return rect;
    }

    public final Rect d(Activity activity) {
        DisplayCutout f;
        k61.e(activity, "activity");
        Rect rect = new Rect();
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            if (n2.a.a(activity)) {
                Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
                if (invoke == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
                rect.set((Rect) invoke);
            } else {
                Object invoke2 = obj.getClass().getDeclaredMethod("getAppBounds", null).invoke(obj, null);
                if (invoke2 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
                }
                rect.set((Rect) invoke2);
            }
        } catch (IllegalAccessException e) {
            Log.w(b, e);
            i(activity, rect);
        } catch (NoSuchFieldException e2) {
            Log.w(b, e2);
            i(activity, rect);
        } catch (NoSuchMethodException e3) {
            Log.w(b, e3);
            i(activity, rect);
        } catch (InvocationTargetException e4) {
            Log.w(b, e4);
            i(activity, rect);
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        Point point = new Point();
        eg0 eg0Var = eg0.a;
        k61.d(defaultDisplay, "currentDisplay");
        eg0Var.a(defaultDisplay, point);
        n2 n2Var = n2.a;
        if (!n2Var.a(activity)) {
            int g = g(activity);
            int i = rect.bottom;
            if (i + g == point.y) {
                rect.bottom = i + g;
            } else {
                int i2 = rect.right;
                if (i2 + g == point.x) {
                    rect.right = i2 + g;
                } else if (rect.left == g) {
                    rect.left = 0;
                }
            }
        }
        if ((rect.width() < point.x || rect.height() < point.y) && !n2Var.a(activity) && (f = f(defaultDisplay)) != null) {
            int i3 = rect.left;
            jg0 jg0Var = jg0.a;
            if (i3 == jg0Var.b(f)) {
                rect.left = 0;
            }
            if (point.x - rect.right == jg0Var.c(f)) {
                rect.right += jg0Var.c(f);
            }
            if (rect.top == jg0Var.d(f)) {
                rect.top = 0;
            }
            if (point.y - rect.bottom == jg0Var.a(f)) {
                rect.bottom += jg0Var.a(f);
            }
        }
        return rect;
    }

    public final Rect e(Activity activity) {
        k61.e(activity, "activity");
        Configuration configuration = activity.getResources().getConfiguration();
        try {
            Field declaredField = Configuration.class.getDeclaredField("windowConfiguration");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(configuration);
            Object invoke = obj.getClass().getDeclaredMethod("getBounds", null).invoke(obj, null);
            if (invoke != null) {
                return new Rect((Rect) invoke);
            }
            throw new NullPointerException("null cannot be cast to non-null type android.graphics.Rect");
        } catch (IllegalAccessException e) {
            Log.w(b, e);
            return d(activity);
        } catch (NoSuchFieldException e2) {
            Log.w(b, e2);
            return d(activity);
        } catch (NoSuchMethodException e3) {
            Log.w(b, e3);
            return d(activity);
        } catch (InvocationTargetException e4) {
            Log.w(b, e4);
            return d(activity);
        }
    }

    public final Point h(Display display) {
        k61.e(display, "display");
        Point point = new Point();
        eg0.a.a(display, point);
        return point;
    }
}
