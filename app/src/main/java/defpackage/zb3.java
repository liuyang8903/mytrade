package defpackage;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.MotionLayout;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public abstract class zb3 extends m91 {

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class a extends zb3 {
        a() {
        }

        @Override // defpackage.zb3
        public void g(View view, float f) {
            view.setAlpha(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class b extends zb3 {
        float[] h = new float[1];
        protected androidx.constraintlayout.widget.a i;

        b() {
        }

        @Override // defpackage.zb3
        public void g(View view, float f) {
            this.h[0] = a(f);
            this.i.i(view, this.h);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class c extends zb3 {
        c() {
        }

        @Override // defpackage.zb3
        public void g(View view, float f) {
            view.setElevation(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class e extends zb3 {
        boolean h = false;

        e() {
        }

        @Override // defpackage.zb3
        public void g(View view, float f) {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(a(f));
                return;
            }
            if (this.h) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.h = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(a(f)));
                } catch (IllegalAccessException e) {
                    Log.e("ViewOscillator", "unable to setProgress", e);
                } catch (InvocationTargetException e2) {
                    Log.e("ViewOscillator", "unable to setProgress", e2);
                }
            }
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class f extends zb3 {
        f() {
        }

        @Override // defpackage.zb3
        public void g(View view, float f) {
            view.setRotation(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class g extends zb3 {
        g() {
        }

        @Override // defpackage.zb3
        public void g(View view, float f) {
            view.setRotationX(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class h extends zb3 {
        h() {
        }

        @Override // defpackage.zb3
        public void g(View view, float f) {
            view.setRotationY(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class i extends zb3 {
        i() {
        }

        @Override // defpackage.zb3
        public void g(View view, float f) {
            view.setScaleX(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class j extends zb3 {
        j() {
        }

        @Override // defpackage.zb3
        public void g(View view, float f) {
            view.setScaleY(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class k extends zb3 {
        k() {
        }

        @Override // defpackage.zb3
        public void g(View view, float f) {
            view.setTranslationX(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class l extends zb3 {
        l() {
        }

        @Override // defpackage.zb3
        public void g(View view, float f) {
            view.setTranslationY(a(f));
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    static class m extends zb3 {
        m() {
        }

        @Override // defpackage.zb3
        public void g(View view, float f) {
            view.setTranslationZ(a(f));
        }
    }

    public static zb3 f(String str) {
        if (str.startsWith("CUSTOM")) {
            return new b();
        }
        switch (str) {
            case "rotationX":
                return new g();
            case "rotationY":
                return new h();
            case "translationX":
                return new k();
            case "translationY":
                return new l();
            case "translationZ":
                return new m();
            case "progress":
                return new e();
            case "scaleX":
                return new i();
            case "scaleY":
                return new j();
            case "waveVariesBy":
                return new a();
            case "rotation":
                return new f();
            case "elevation":
                return new c();
            case "transitionPathRotate":
                return new d();
            case "alpha":
                return new a();
            case "waveOffset":
                return new a();
            default:
                return null;
        }
    }

    public abstract void g(View view, float f2);

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public static class d extends zb3 {
        public void h(View view, float f, double d, double d2) {
            view.setRotation(a(f) + ((float) Math.toDegrees(Math.atan2(d2, d))));
        }

        @Override // defpackage.zb3
        public void g(View view, float f) {
        }
    }
}
