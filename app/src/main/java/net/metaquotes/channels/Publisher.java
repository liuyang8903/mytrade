package net.metaquotes.channels;

import android.os.Handler;
import android.os.Message;
import defpackage.e82;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e729e9dde62c6279a7bbc60b7926be40849d459299a5b2a4cd6d7f11d43b1cc4 */
/* loaded from: classes.dex */
public class Publisher {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static volatile Handler _sHandler;
    private static Message _sLast;
    private static final Map<Integer, List<WeakReference<e82>>> _sHandlers = new HashMap();
    private static final Object _sLock = new Object();

    public static synchronized void clearLast(Message message) {
        synchronized (Publisher.class) {
            if (_sLast == message) {
                _sLast = null;
            }
        }
    }

    public static void notifyHandlers(int i, int i2, int i3, Object obj) {
        List<WeakReference<e82>> list;
        synchronized (_sLock) {
            list = _sHandlers.get(Integer.valueOf(i));
        }
        if (list == null) {
            return;
        }
        for (int i4 = 0; i4 < list.size(); i4++) {
            e82 e82Var = list.get(i4).get();
            if (e82Var != null) {
                try {
                    e82Var.a(i2, i3, obj);
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void publish(int i, int i2, int i3, Object obj) {
        pumpMessage(i, i2, i3, obj);
    }

    public static boolean pumpMessage(int i, int i2, int i3, Object obj) {
        if (_sHandler != null) {
            return sendMessage(i, i2, i3, obj);
        }
        return false;
    }

    private static synchronized boolean sendMessage(int i, int i2, int i3, Object obj) {
        synchronized (Publisher.class) {
            Message message = _sLast;
            if (message != null && message.what == i && message.arg1 == i2 && message.arg2 == i3 && message.obj == obj) {
                return false;
            }
            Message obtain = Message.obtain(_sHandler, i, i2, i3, obj);
            if (!_sHandler.sendMessage(obtain)) {
                return false;
            }
            _sLast = obtain;
            return true;
        }
    }

    public static void setHandler(Handler handler) {
        _sHandler = handler;
    }

    public static void subscribe(int i, e82 e82Var) {
        List<WeakReference<e82>> list;
        if (e82Var == null) {
            return;
        }
        synchronized (_sLock) {
            try {
                Map<Integer, List<WeakReference<e82>>> map = _sHandlers;
                if (map.containsKey(Integer.valueOf(i))) {
                    list = map.get(Integer.valueOf(i));
                } else {
                    ArrayList arrayList = new ArrayList();
                    map.put(Integer.valueOf(i), arrayList);
                    list = arrayList;
                }
                if (list != null) {
                    list.add(new WeakReference<>(e82Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void unsubscribe(int i, e82 e82Var) {
        synchronized (_sLock) {
            try {
                List<WeakReference<e82>> list = _sHandlers.get(Integer.valueOf(i));
                if (list == null) {
                    return;
                }
                int size = list.size() - 1;
                while (true) {
                    if (size < 0) {
                        break;
                    }
                    e82 e82Var2 = list.get(size).get();
                    if (e82Var2 == null) {
                        list.remove(size);
                    } else if (e82Var2 == e82Var) {
                        list.remove(size);
                        break;
                    }
                    size--;
                }
                if (list.size() == 0) {
                    _sHandlers.remove(Integer.valueOf(i));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static void publish(int i, int i2, int i3) {
        pumpMessage(i, i2, i3, null);
    }

    public static void publish(int i) {
        pumpMessage(i, 0, 0, null);
    }
}
