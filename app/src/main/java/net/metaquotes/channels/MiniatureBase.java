package net.metaquotes.channels;

import defpackage.eg1;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
public class MiniatureBase {
    private native boolean add(int i, byte[] bArr, byte[] bArr2, int i2, int i3);

    public boolean a(eg1 eg1Var, byte[] bArr, byte[] bArr2, int i, int i2) {
        return add(eg1Var.ordinal(), bArr, bArr2, i, i2);
    }
}
