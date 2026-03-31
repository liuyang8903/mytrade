package defpackage;

import com.google.android.gms.fido.fido2.api.common.a;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public enum ui0 implements a {
    ED256(-260),
    ED512(-261),
    ED25519(-8),
    ES256(-7),
    ES384(-35),
    ES512(-36);

    private final int m;

    ui0(int i) {
        this.m = i;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.a
    public int d() {
        return this.m;
    }
}
