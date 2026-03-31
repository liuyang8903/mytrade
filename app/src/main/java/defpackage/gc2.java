package defpackage;

import com.google.android.gms.fido.fido2.api.common.a;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public enum gc2 implements a {
    RS256(-257),
    RS384(-258),
    RS512(-259),
    LEGACY_RS1(-262),
    PS256(-37),
    PS384(-38),
    PS512(-39),
    RS1(-65535);

    private final int m;

    gc2(int i) {
        this.m = i;
    }

    @Override // com.google.android.gms.fido.fido2.api.common.a
    public int d() {
        return this.m;
    }
}
