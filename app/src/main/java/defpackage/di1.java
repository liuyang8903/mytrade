package defpackage;

import android.os.Build;
import android.view.View;
import android.window.BackEvent;
import android.window.OnBackAnimationCallback;
import android.window.OnBackInvokedCallback;
import java.util.Objects;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class di1 {
    private final d a;
    private final ci1 b;
    private final View c;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class b implements d {
        private OnBackInvokedCallback a;

        private b() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:3:0x0005, code lost:
        
            r2 = r2.findOnBackInvokedDispatcher();
         */
        @Override // di1.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void a(android.view.View r2) {
            /*
                r1 = this;
                android.window.OnBackInvokedCallback r0 = r1.a
                if (r0 != 0) goto L5
                goto Lb
            L5:
                android.window.OnBackInvokedDispatcher r2 = defpackage.ei1.a(r2)
                if (r2 != 0) goto Lc
            Lb:
                return
            Lc:
                android.window.OnBackInvokedCallback r0 = r1.a
                defpackage.u6.a(r2, r0)
                r2 = 0
                r1.a = r2
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: di1.b.a(android.view.View):void");
        }

        /* JADX WARN: Code restructure failed: missing block: B:3:0x0005, code lost:
        
            r3 = r3.findOnBackInvokedDispatcher();
         */
        @Override // di1.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void b(defpackage.ci1 r2, android.view.View r3, boolean r4) {
            /*
                r1 = this;
                android.window.OnBackInvokedCallback r0 = r1.a
                if (r0 == 0) goto L5
                goto Lb
            L5:
                android.window.OnBackInvokedDispatcher r3 = defpackage.ei1.a(r3)
                if (r3 != 0) goto Lc
            Lb:
                return
            Lc:
                android.window.OnBackInvokedCallback r2 = r1.c(r2)
                r1.a = r2
                if (r4 == 0) goto L18
                r4 = 1000000(0xf4240, float:1.401298E-39)
                goto L19
            L18:
                r4 = 0
            L19:
                defpackage.w6.a(r3, r4, r2)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: di1.b.b(ci1, android.view.View, boolean):void");
        }

        OnBackInvokedCallback c(final ci1 ci1Var) {
            Objects.requireNonNull(ci1Var);
            return new OnBackInvokedCallback() { // from class: fi1
                public final void onBackInvoked() {
                    ci1.this.a();
                }
            };
        }

        boolean d() {
            return this.a != null;
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private static class c extends b {

        /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
        class a implements OnBackAnimationCallback {
            final /* synthetic */ ci1 a;

            a(ci1 ci1Var) {
                this.a = ci1Var;
            }

            public void onBackCancelled() {
                if (c.this.d()) {
                    this.a.d();
                }
            }

            public void onBackInvoked() {
                this.a.a();
            }

            public void onBackProgressed(BackEvent backEvent) {
                if (c.this.d()) {
                    this.a.b(new kb(backEvent));
                }
            }

            public void onBackStarted(BackEvent backEvent) {
                if (c.this.d()) {
                    this.a.c(new kb(backEvent));
                }
            }
        }

        private c() {
            super();
        }

        @Override // di1.b
        OnBackInvokedCallback c(ci1 ci1Var) {
            return new a(ci1Var);
        }
    }

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    private interface d {
        void a(View view);

        void b(ci1 ci1Var, View view, boolean z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public di1(View view) {
        this((ci1) view, view);
    }

    private static d a() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            return new c();
        }
        if (i >= 33) {
            return new b();
        }
        return null;
    }

    private void d(boolean z) {
        d dVar = this.a;
        if (dVar != null) {
            dVar.b(this.b, this.c, z);
        }
    }

    public boolean b() {
        return this.a != null;
    }

    public void c() {
        d(false);
    }

    public void e() {
        d(true);
    }

    public void f() {
        d dVar = this.a;
        if (dVar != null) {
            dVar.a(this.c);
        }
    }

    public di1(ci1 ci1Var, View view) {
        this.a = a();
        this.b = ci1Var;
        this.c = view;
    }
}
