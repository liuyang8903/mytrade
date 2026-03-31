package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.ad0;
import defpackage.k61;
import defpackage.ob1;
import defpackage.yv1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class c implements l {
    private final ad0 m;
    private final l n;

    /* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[i.a.values().length];
            try {
                iArr[i.a.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[i.a.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[i.a.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[i.a.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[i.a.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[i.a.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[i.a.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            a = iArr;
        }
    }

    public c(ad0 ad0Var, l lVar) {
        k61.e(ad0Var, "defaultLifecycleObserver");
        this.m = ad0Var;
        this.n = lVar;
    }

    @Override // androidx.lifecycle.l
    public void b(ob1 ob1Var, i.a aVar) {
        k61.e(ob1Var, "source");
        k61.e(aVar, "event");
        switch (a.a[aVar.ordinal()]) {
            case 1:
                this.m.q(ob1Var);
                break;
            case 2:
                this.m.e(ob1Var);
                break;
            case 3:
                this.m.l(ob1Var);
                break;
            case 4:
                this.m.g(ob1Var);
                break;
            case 5:
                this.m.c(ob1Var);
                break;
            case 6:
                this.m.j(ob1Var);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                throw new yv1();
        }
        l lVar = this.n;
        if (lVar != null) {
            lVar.b(ob1Var, aVar);
        }
    }
}
