package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public abstract class fp3 {
    public static zo3 a(zo3 zo3Var) {
        return !(zo3Var instanceof cp3) ? zo3Var instanceof ap3 ? zo3Var : zo3Var instanceof Serializable ? new ap3(zo3Var) : new cp3(zo3Var) : zo3Var;
    }

    public static zo3 b(Object obj) {
        return new dp3(obj);
    }
}
