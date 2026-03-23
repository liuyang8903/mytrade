package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import defpackage.ix0;
import defpackage.jb3;
import defpackage.kw1;
import defpackage.rp1;
import defpackage.yx3;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
abstract class n extends yx3 {
    private final int e;

    protected n(byte[] bArr) {
        kw1.a(bArr.length == 25);
        this.e = Arrays.hashCode(bArr);
    }

    protected static byte[] h(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e) {
            throw new AssertionError(e);
        }
    }

    abstract byte[] V();

    @Override // defpackage.jb3
    public final int c() {
        return this.e;
    }

    @Override // defpackage.jb3
    public final ix0 d() {
        return rp1.V(V());
    }

    public final boolean equals(Object obj) {
        ix0 d;
        if (obj != null && (obj instanceof jb3)) {
            try {
                jb3 jb3Var = (jb3) obj;
                if (jb3Var.c() == this.e && (d = jb3Var.d()) != null) {
                    return Arrays.equals(V(), (byte[]) rp1.h(d));
                }
                return false;
            } catch (RemoteException e) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.e;
    }
}
