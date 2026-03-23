package com.google.android.gms.cloudmessaging;

import android.os.Looper;
import android.os.Message;
import defpackage.fk3;

/* compiled from: r8-map-id-20b0a690ca27d3c2fd627973c59e0dd9181c1faa1595dcda116b98c6d5d2770e */
/* loaded from: classes.dex */
final class c extends fk3 {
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
