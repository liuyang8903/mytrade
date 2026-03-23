package androidx.lifecycle;

import androidx.lifecycle.i;
import defpackage.bo1;
import defpackage.cb0;
import defpackage.p61;
import defpackage.v11;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class c implements l {
    private final cb0 m;
    private final l n;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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

    public c(cb0 cb0Var, l lVar) {
        v11.e(cb0Var, "defaultLifecycleObserver");
        this.m = cb0Var;
        this.n = lVar;
    }

    @Override // androidx.lifecycle.l
    public void b(p61 p61Var, i.a aVar) {
        v11.e(p61Var, "source");
        v11.e(aVar, "event");
        switch (a.a[aVar.ordinal()]) {
            case 1:
                this.m.n(p61Var);
                break;
            case 2:
                this.m.d(p61Var);
                break;
            case 3:
                this.m.j(p61Var);
                break;
            case 4:
                this.m.e(p61Var);
                break;
            case 5:
                this.m.c(p61Var);
                break;
            case 6:
                this.m.g(p61Var);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
            default:
                throw new bo1();
        }
        l lVar = this.n;
        if (lVar != null) {
            lVar.b(p61Var, aVar);
        }
    }
}
