package defpackage;

import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class wl3 extends br3 implements ns3 {
    private static final wl3 zza;
    private hr3 zze = br3.q();

    static {
        wl3 wl3Var = new wl3();
        zza = wl3Var;
        br3.u(wl3.class, wl3Var);
    }

    private wl3() {
    }

    static /* synthetic */ void D(wl3 wl3Var, yl3 yl3Var) {
        yl3Var.getClass();
        hr3 hr3Var = wl3Var.zze;
        if (!hr3Var.c()) {
            wl3Var.zze = br3.r(hr3Var);
        }
        wl3Var.zze.add(yl3Var);
    }

    public static pl3 z() {
        return (pl3) zza.v();
    }

    public final yl3 B(int i) {
        return (yl3) this.zze.get(0);
    }

    public final List C() {
        return this.zze;
    }

    @Override // defpackage.br3
    protected final Object y(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return br3.t(zza, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"zze", yl3.class});
        }
        if (i2 == 3) {
            return new wl3();
        }
        wk3 wk3Var = null;
        if (i2 == 4) {
            return new pl3(wk3Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
