package net.metaquotes.channels;

import defpackage.dm1;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class MiniatureBase {
    private native boolean add(int i, byte[] bArr, byte[] bArr2, int i2, int i3);

    public boolean a(dm1 dm1Var, byte[] bArr, byte[] bArr2, int i, int i2) {
        return add(dm1Var.ordinal(), bArr, bArr2, i, i2);
    }
}
