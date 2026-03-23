package net.metaquotes.metatrader4;

import java.io.Serializable;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
