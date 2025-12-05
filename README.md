Chat en Ligne – Projet Java

Ce projet propose une application de chat en ligne simple basée sur sockets en Java.  
Un serveur accepte plusieurs clients et relaie les messages à tous les utilisateurs connectés.

## Fonctionnement

Le système repose sur quatre classes principales :

- **ChatServer** : lance un serveur qui écoute sur le port 1255 et accepte les connexions entrantes.
- **ChatClient** : permet à un utilisateur de se connecter au serveur, d'envoyer et de recevoir des messages via la console.
- **ClientRoom** : maintient la liste des connexions actives et diffuse les messages à tous les clients.
- **Connection** : représente un client connecté et gère l'envoi/la réception des messages dans un thread dédié.

## Utilisation

### Lancer le serveur
Exécuter la classe :

