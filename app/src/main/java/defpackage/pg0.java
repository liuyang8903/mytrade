package defpackage;

import com.google.android.gms.fido.fido2.api.common.a;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public enum pg0 implements a {
    ED256(-260),
    ED512(-261),
    ED25519(-8),
    ES256(-7),
    ES384(-35),
    ES512(-36);

    private final int m;

    pg0(int i) {
        this.m = i;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.a
    public int a() {
        return this.m;
    }
}
