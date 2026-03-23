package com.google.firebase;

import android.os.Parcel;
import android.os.Parcelable;
import defpackage.by1;
import defpackage.m20;
import defpackage.sa0;
import defpackage.v11;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public final class Timestamp implements Comparable<Timestamp>, Parcelable {
    private final long m;
    private final int n;
    public static final b o = new b(null);
    public static final Parcelable.Creator<Timestamp> CREATOR = new a();

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class a implements Parcelable.Creator {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Timestamp createFromParcel(Parcel parcel) {
            v11.e(parcel, "source");
            return new Timestamp(parcel.readLong(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Timestamp[] newArray(int i) {
            return new Timestamp[i];
        }
    }

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static final class b {
        public /* synthetic */ b(sa0 sa0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final void b(long j, int i) {
            if (i < 0 || i >= 1000000000) {
                throw new IllegalArgumentException(("Timestamp nanoseconds out of range: " + i).toString());
            }
            if (-62135596800L > j || j >= 253402300800L) {
                throw new IllegalArgumentException(("Timestamp seconds out of range: " + j).toString());
            }
        }

        private b() {
        }
    }

    public Timestamp(long j, int i) {
        o.b(j, i);
        this.m = j;
        this.n = i;
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Timestamp timestamp) {
        v11.e(timestamp, "other");
        return m20.b(this, timestamp, new by1() { // from class: com.google.firebase.Timestamp.c
            @Override // defpackage.k41
            public Object get(Object obj) {
                return Long.valueOf(((Timestamp) obj).c());
            }
        }, new by1() { // from class: com.google.firebase.Timestamp.d
            @Override // defpackage.k41
            public Object get(Object obj) {
                return Integer.valueOf(((Timestamp) obj).b());
            }
        });
    }

    public final int b() {
        return this.n;
    }

    public final long c() {
        return this.m;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof Timestamp) && compareTo((Timestamp) obj) == 0;
        }
        return true;
    }

    public int hashCode() {
        long j = this.m;
        return (((((int) j) * 1369) + ((int) (j >> 32))) * 37) + this.n;
    }

    public String toString() {
        return "Timestamp(seconds=" + this.m + ", nanoseconds=" + this.n + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        v11.e(parcel, "dest");
        parcel.writeLong(this.m);
        parcel.writeInt(this.n);
    }
}
