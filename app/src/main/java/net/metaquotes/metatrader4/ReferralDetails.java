package net.metaquotes.metatrader4;

import java.io.Serializable;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class ReferralDetails implements Serializable {
    public String m;
    public long n;
    public long o;
    public long p = Long.MIN_VALUE;
    public int q;

    public final boolean a() {
        int i = this.q;
        return i == 0 || i == 4;
    }
}
