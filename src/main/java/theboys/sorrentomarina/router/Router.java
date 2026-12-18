package theboys.sorrentomarina.router;

import theboys.sorrentomarina.actions.actionsUtils.Action;
import theboys.sorrentomarina.actions.actionsUtils.NotFoundAction;

import java.util.HashMap;
import java.util.Map;

/**
 * @author theboys
 */
class Router {

  private final /*@ spec_public @*/ Map<HttpMethod, Map<String, Action>> actionMap;

  //@ public invariant actionMap != null;

  /**
   * Costruttore
   *
   * @param actionMap
   */
  /*@ public normal_behavior
    @   requires actionMap != null;
    @   ensures this.actionMap == actionMap;
    @*/
  public Router(Map<HttpMethod, Map<String, Action>> actionMap) {
    this.actionMap = actionMap;
  }

  /**
   * Aggiunta alla Route
   *
   * @param method
   * @param url
   * @param action
   * @return
   */
  /*@ public normal_behavior
    @   requires method != null && url != null && action != null;
    @   ensures \result == this;
    @   ensures actionMap.get(method) != null;
    @*/
  public Router addRoute(HttpMethod method, String url, Action action) {
    /*@ nullable @*/ Map<String, Action> routes = actionMap.get(method);
    if (routes == null) {
      routes = new HashMap<>();
      actionMap.put(method, routes);
    }
    routes.put(url, action);
    return this;
  }

  /**
   * get Route
   *
   * @param url
   * @param action
   * @return
   */
  /*@ public normal_behavior
    @   requires url != null && action != null;
    @   ensures \result == this;
    @   ensures actionMap.containsKey(HttpMethod.GET);
    @*/
  public Router get(String url, Action action) {
    return addRoute(HttpMethod.GET, url, action);
  }

  /**
   * post Route
   *
   * @param url
   * @param action
   * @return
   */
  /*@ public normal_behavior
    @   requires url != null && action != null;
    @   ensures \result == this;
    @   ensures actionMap.containsKey(HttpMethod.POST);
    @*/
  public Router post(String url, Action action) {
    return addRoute(HttpMethod.POST, url, action);
  }

  /**
   * gestione della Route
   *
   * @param method
   * @param route
   * @return Action
   */
  /*@ public normal_behavior
    @   requires method != null && route != null;
    @   ensures \result != null;
    @   ensures actionMap.get(method) == null ==> \result instanceof NotFoundAction;
    @*/
  public Action handleRoute(HttpMethod method, String route) {
    /*@ nullable @*/ Map<String, Action> routes = actionMap.get(method);
    if (routes == null) {
      return new NotFoundAction();
    }
    /*@ nullable @*/ Action action = routes.get(route);
    if (action == null) {
      return new NotFoundAction();
    }
    return action;
  }

  /**
   *
   * @return una map
   */
  //@ ensures \result == actionMap;
  public /*@ pure @*/ Map<HttpMethod, Map<String, Action>> getActionMap() {
    return actionMap;
  }
}
