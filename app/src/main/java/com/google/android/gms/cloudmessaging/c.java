package com.google.android.gms.cloudmessaging;

import android.os.Looper;
import android.os.Message;
import defpackage.j04;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
final class c extends j04 {
    final /* synthetic */ a b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    c(a aVar, Looper looper) {
        super(looper);
        this.b = aVar;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        a.g(this.b, message);
    }
}
