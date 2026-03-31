package com.google.firebase.messaging;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.cloudmessaging.CloudMessage;
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class FirebaseMessagingService extends EnhancedIntentService {
    private static final Queue s = new ArrayDeque(10);
    private com.google.android.gms.cloudmessaging.a r;

    private boolean k(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Queue queue = s;
        if (!queue.contains(str)) {
            if (queue.size() >= 10) {
                queue.remove();
            }
            queue.add(str);
            return false;
        }
        if (!Log.isLoggable("FirebaseMessaging", 3)) {
            return true;
        }
        Log.d("FirebaseMessaging", "Received duplicate message: " + str);
        return true;
    }

    private void l(Intent intent) {
        Bundle extras = intent.getExtras();
        if (extras == null) {
            extras = new Bundle();
        }
        extras.remove("androidx.content.wakelockid");
        if (p.t(extras)) {
            p pVar = new p(extras);
            ExecutorService e = e.e();
            try {
                if (new c(this, pVar, e).a()) {
                    return;
                }
                e.shutdown();
                if (n.D(intent)) {
                    n.w(intent);
                }
            } finally {
                e.shutdown();
            }
        }
        q(new RemoteMessage(extras));
    }

    private String m(Intent intent) {
        String stringExtra = intent.getStringExtra("google.message_id");
        return stringExtra == null ? intent.getStringExtra("message_id") : stringExtra;
    }

    private com.google.android.gms.cloudmessaging.a n(Context context) {
        if (this.r == null) {
            this.r = new com.google.android.gms.cloudmessaging.a(context.getApplicationContext());
        }
        return this.r;
    }

    private void o(Intent intent) {
        if (!k(intent.getStringExtra("google.message_id"))) {
            u(intent);
        }
        n(this).b(new CloudMessage(intent));
    }

    private void u(Intent intent) {
        String stringExtra;
        stringExtra = intent.getStringExtra("message_type");
        if (stringExtra == null) {
            stringExtra = "gcm";
        }
        switch (stringExtra) {
            case "deleted_messages":
                p();
                break;
            case "gcm":
                n.y(intent);
                l(intent);
                break;
            case "send_error":
                t(m(intent), new x(intent.getStringExtra("error")));
                break;
            case "send_event":
                r(intent.getStringExtra("google.message_id"));
                break;
            default:
                Log.w("FirebaseMessaging", "Received message with unknown type: " + stringExtra);
                break;
        }
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    protected Intent f(Intent intent) {
        return y.b().c();
    }

    @Override // com.google.firebase.messaging.EnhancedIntentService
    public void g(Intent intent) {
        String action = intent.getAction();
        if ("com.google.android.c2dm.intent.RECEIVE".equals(action) || "com.google.firebase.messaging.RECEIVE_DIRECT_BOOT".equals(action)) {
            o(intent);
            return;
        }
        if ("com.google.firebase.messaging.NEW_TOKEN".equals(action)) {
            s(intent.getStringExtra("token"));
            return;
        }
        Log.d("FirebaseMessaging", "Unknown intent action: " + intent.getAction());
    }

    public void p() {
    }

    public void q(RemoteMessage remoteMessage) {
    }

    public void r(String str) {
    }

    public void s(String str) {
    }

    public void t(String str, Exception exc) {
    }
}
