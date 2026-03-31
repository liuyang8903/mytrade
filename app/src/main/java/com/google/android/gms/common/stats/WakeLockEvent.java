package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.pi2;
import java.util.List;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
@Deprecated
/* loaded from: classes.dex */
public final class WakeLockEvent extends StatsEvent {
    public static final Parcelable.Creator<WakeLockEvent> CREATOR = new a();
    private final boolean A;
    final int m;
    private final long n;
    private final int o;
    private final String p;
    private final String q;
    private final String r;
    private final int s;
    private final List t;
    private final String u;
    private final long v;
    private final int w;
    private final String x;
    private final float y;
    private final long z;

    WakeLockEvent(int i, long j, int i2, String str, int i3, List list, String str2, long j2, int i4, String str3, String str4, float f, long j3, String str5, boolean z) {
        this.m = i;
        this.n = j;
        this.o = i2;
        this.p = str;
        this.q = str3;
        this.r = str5;
        this.s = i3;
        this.t = list;
        this.u = str2;
        this.v = j2;
        this.w = i4;
        this.x = str4;
        this.y = f;
        this.z = j3;
        this.A = z;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final int m0() {
        return this.o;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long n0() {
        return this.n;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String o0() {
        List list = this.t;
        String join = list == null ? "" : TextUtils.join(",", list);
        int i = this.w;
        String str = this.q;
        String str2 = this.x;
        float f = this.y;
        String str3 = this.r;
        int i2 = this.s;
        String str4 = this.p;
        boolean z = this.A;
        StringBuilder sb = new StringBuilder();
        sb.append("\t");
        sb.append(str4);
        sb.append("\t");
        sb.append(i2);
        sb.append("\t");
        sb.append(join);
        sb.append("\t");
        sb.append(i);
        sb.append("\t");
        if (str == null) {
            str = "";
        }
        sb.append(str);
        sb.append("\t");
        if (str2 == null) {
            str2 = "";
        }
        sb.append(str2);
        sb.append("\t");
        sb.append(f);
        sb.append("\t");
        sb.append(str3 != null ? str3 : "");
        sb.append("\t");
        sb.append(z);
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int a = pi2.a(parcel);
        pi2.l(parcel, 1, this.m);
        pi2.o(parcel, 2, this.n);
        pi2.t(parcel, 4, this.p, false);
        pi2.l(parcel, 5, this.s);
        pi2.v(parcel, 6, this.t, false);
        pi2.o(parcel, 8, this.v);
        pi2.t(parcel, 10, this.q, false);
        pi2.l(parcel, 11, this.o);
        pi2.t(parcel, 12, this.u, false);
        pi2.t(parcel, 13, this.x, false);
        pi2.l(parcel, 14, this.w);
        pi2.i(parcel, 15, this.y);
        pi2.o(parcel, 16, this.z);
        pi2.t(parcel, 17, this.r, false);
        pi2.c(parcel, 18, this.A);
        pi2.b(parcel, a);
    }
}
