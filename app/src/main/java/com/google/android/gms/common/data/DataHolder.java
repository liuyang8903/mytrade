package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.Log;
import com.google.android.gms.common.annotation.KeepName;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.z72;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
@KeepName
/* loaded from: classes.dex */
public final class DataHolder extends AbstractSafeParcelable implements Closeable {
    public static final Parcelable.Creator<DataHolder> CREATOR = new c();
    private static final a w = new b(new String[0], null);
    final int m;
    private final String[] n;
    Bundle o;
    private final CursorWindow[] p;
    private final int q;
    private final Bundle r;
    int[] s;
    int t;
    boolean u = false;
    private boolean v = true;

    /* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
    public static class a {
        private final String[] a;
        private final ArrayList b = new ArrayList();
        private final HashMap c = new HashMap();
    }

    DataHolder(int i, String[] strArr, CursorWindow[] cursorWindowArr, int i2, Bundle bundle) {
        this.m = i;
        this.n = strArr;
        this.p = cursorWindowArr;
        this.q = i2;
        this.r = bundle;
    }

    public Bundle c0() {
        return this.r;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this) {
            try {
                if (!this.u) {
                    this.u = true;
                    int i = 0;
                    while (true) {
                        CursorWindow[] cursorWindowArr = this.p;
                        if (i >= cursorWindowArr.length) {
                            break;
                        }
                        cursorWindowArr[i].close();
                        i++;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public int d0() {
        return this.q;
    }

    protected final void finalize() {
        try {
            if (this.v && this.p.length > 0 && !isClosed()) {
                close();
                Log.e("DataBuffer", "Internal data leak within a DataBuffer object detected!  Be sure to explicitly call release() on all DataBuffer extending objects when you are done with them. (internal object: " + toString() + ")");
            }
        } finally {
            super.finalize();
        }
    }

    public final void g0() {
        this.o = new Bundle();
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = this.n;
            if (i2 >= strArr.length) {
                break;
            }
            this.o.putInt(strArr[i2], i2);
            i2++;
        }
        this.s = new int[this.p.length];
        int i3 = 0;
        while (true) {
            CursorWindow[] cursorWindowArr = this.p;
            if (i >= cursorWindowArr.length) {
                this.t = i3;
                return;
            }
            this.s[i] = i3;
            i3 += this.p[i].getNumRows() - (i3 - cursorWindowArr[i].getStartPosition());
            i++;
        }
    }

    public boolean isClosed() {
        boolean z;
        synchronized (this) {
            z = this.u;
        }
        return z;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        String[] strArr = this.n;
        int a2 = z72.a(parcel);
        z72.u(parcel, 1, strArr, false);
        z72.w(parcel, 2, this.p, i, false);
        z72.l(parcel, 3, d0());
        z72.e(parcel, 4, c0(), false);
        z72.l(parcel, 1000, this.m);
        z72.b(parcel, a2);
        if ((i & 1) != 0) {
            close();
        }
    }
}
