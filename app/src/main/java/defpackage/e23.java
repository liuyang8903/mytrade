package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public final class e23 extends CancellationException {
    public final transient p71 m;

    public e23(String str, p71 p71Var) {
        super(str);
        this.m = p71Var;
    }

    public e23(String str) {
        this(str, null);
    }
}
