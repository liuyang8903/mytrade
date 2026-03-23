package defpackage;

import com.google.android.gms.fido.fido2.api.common.a;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public enum w22 implements a {
    RS256(-257),
    RS384(-258),
    RS512(-259),
    LEGACY_RS1(-262),
    PS256(-37),
    PS384(-38),
    PS512(-39),
    RS1(-65535);

    private final int m;

    w22(int i) {
        this.m = i;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.a
    public int a() {
        return this.m;
    }
}
