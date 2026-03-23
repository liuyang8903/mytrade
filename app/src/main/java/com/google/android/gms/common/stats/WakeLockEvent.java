package com.google.android.gms.common.stats;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import defpackage.z72;
import java.util.List;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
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
    public final int c0() {
        return this.o;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final long d0() {
        return this.n;
    }

    @Override // com.google.android.gms.common.stats.StatsEvent
    public final String g0() {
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
        int a = z72.a(parcel);
        z72.l(parcel, 1, this.m);
        z72.o(parcel, 2, this.n);
        z72.t(parcel, 4, this.p, false);
        z72.l(parcel, 5, this.s);
        z72.v(parcel, 6, this.t, false);
        z72.o(parcel, 8, this.v);
        z72.t(parcel, 10, this.q, false);
        z72.l(parcel, 11, this.o);
        z72.t(parcel, 12, this.u, false);
        z72.t(parcel, 13, this.x, false);
        z72.l(parcel, 14, this.w);
        z72.i(parcel, 15, this.y);
        z72.o(parcel, 16, this.z);
        z72.t(parcel, 17, this.r, false);
        z72.c(parcel, 18, this.A);
        z72.b(parcel, a);
    }
}
